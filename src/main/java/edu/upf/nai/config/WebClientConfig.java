package edu.upf.nai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.InMemoryReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.security.oauth2.client.web.server.UnAuthenticatedServerOAuth2AuthorizedClientRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
	
	@Value("${Oauth.clientID}")
	private String clientID;

	@Value("${Oauth.secretID}")
	private String secretID;
	
	@Value("${Oauth.scope}")
	private String scope;

	@Value("${Oauth.tokenUri}")
	private String tokenUri;
	
	ReactiveClientRegistrationRepository clientRegistrations() {
		return new InMemoryReactiveClientRegistrationRepository(ClientRegistration.withRegistrationId("si-nai")
				.authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
				.clientId(clientID)
				.clientSecret(secretID)
				.scope(scope)
				.tokenUri(tokenUri).build());
	}

	@Bean
	WebClient webClient() {
		ServerOAuth2AuthorizedClientExchangeFilterFunction oauth = new ServerOAuth2AuthorizedClientExchangeFilterFunction(
				clientRegistrations(), new UnAuthenticatedServerOAuth2AuthorizedClientRepository());
		oauth.setDefaultClientRegistrationId("si-nai");
		return WebClient.builder().filter(oauth).build();
	}
}