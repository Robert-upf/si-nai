package edu.upf.nai.config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.InMemoryReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.security.oauth2.client.web.server.UnAuthenticatedServerOAuth2AuthorizedClientRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.web.reactive.function.client.WebClient;

import edu.upf.nai.properties.OAuthProperties;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class WebClientConfig {
	
	@Autowired
	private OAuthProperties oauthProperties;
	
	ReactiveClientRegistrationRepository clientRegistrations() {
	
		return new InMemoryReactiveClientRegistrationRepository(ClientRegistration.withRegistrationId(oauthProperties.getClientRegistrationId())
				.authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
				.clientId(oauthProperties.getClientID())
				.clientSecret(oauthProperties.getSecretID())
				.scope(oauthProperties.getScopeDirectori(), oauthProperties.getScopeIdentitat())
				.tokenUri(oauthProperties.getTokenUri()).build());
	}

	@Bean
	WebClient webClient() {
		ServerOAuth2AuthorizedClientExchangeFilterFunction oauth = new ServerOAuth2AuthorizedClientExchangeFilterFunction(
				clientRegistrations(), new UnAuthenticatedServerOAuth2AuthorizedClientRepository());
		oauth.setDefaultClientRegistrationId(oauthProperties.getClientRegistrationId());
		log.info("OAUTH: " + oauth.toString());
		return WebClient.builder().filter(oauth).build();
	}
}