package edu.upf.nai.config;



import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.security.oauth2.client.AuthorizedClientServiceReactiveOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.InMemoryReactiveOAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.InMemoryReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.web.reactive.function.client.WebClient;

import edu.upf.nai.properties.OAuthProperties;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

@Configuration
public class WebClientConfig {
	
	@Autowired
	private OAuthProperties oauthProperties;
	
	ReactiveClientRegistrationRepository clientRegistrations() {
	
		return new InMemoryReactiveClientRegistrationRepository(ClientRegistration.withRegistrationId(oauthProperties.getClientRegistrationId())
				.authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
				.clientId(oauthProperties.getClientID())
				.clientSecret(oauthProperties.getSecretID())
				.scope(oauthProperties.getScopeDirectori(), oauthProperties.getScopeIdentitat(), oauthProperties.getScopeNotifications())
				.tokenUri(oauthProperties.getTokenUri()).build());
	}

	
	@Bean
	WebClient webClient() {
		InMemoryReactiveOAuth2AuthorizedClientService clientService = new InMemoryReactiveOAuth2AuthorizedClientService(clientRegistrations());
		
		AuthorizedClientServiceReactiveOAuth2AuthorizedClientManager authorizedClientManager = new AuthorizedClientServiceReactiveOAuth2AuthorizedClientManager(clientRegistrations(), clientService);

		// Configuració del webClient basant-me en https://stackoverflow.com/questions/63022635/replacement-for-unauthenticatedserveroauth2authorizedclientrepository
		ServerOAuth2AuthorizedClientExchangeFilterFunction oauth = new ServerOAuth2AuthorizedClientExchangeFilterFunction(authorizedClientManager);
		
		// Afegim ConnectionProvider per evitar l'error "readAddress(..) failed: Connection reset by peer que obtenim 
		// algunes vegades en enviar missatges. Informació agafada de: https://github.com/reactor/reactor-netty/issues/1774
		ConnectionProvider provider = ConnectionProvider.builder("fixed")
				.maxConnections(500)							// Max number of connections in the pool
				.maxIdleTime(Duration.ofSeconds(20))			// Time after which idle connections are closed
				.maxLifeTime(Duration.ofSeconds(60))			// Max lifetime for a connection in the pool
				.pendingAcquireTimeout(Duration.ofSeconds(60))	// Max wait time to acquire a connection from the pool
				.evictInBackground(Duration.ofSeconds(120))		// Frequency of eviction of idle connections
				.build();
		
		oauth.setDefaultClientRegistrationId(oauthProperties.getClientRegistrationId());
		return WebClient.builder().filter(oauth).clientConnector(new ReactorClientHttpConnector(HttpClient.create(provider))).build();
	}
}