package org.animefoda.authorizationservice.components

import org.animefoda.authorizationservice.repository.IdentityProviderConfigRepository
import org.springframework.security.oauth2.client.registration.ClientRegistration
import org.springframework.security.oauth2.client.registration.ClientRegistrations
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository
import org.springframework.security.oauth2.core.AuthorizationGrantType
import org.springframework.stereotype.Component
@Component
class DynamicClientRegistrationRepository(
    private val providerRepository: IdentityProviderConfigRepository
): ClientRegistrationRepository {
    override fun findByRegistrationId(registrationId: String): ClientRegistration? {
        val config = providerRepository.findByRegistrationIdAndActiveTrue(registrationId)
            ?: return null

        val builder = if (!config.issuerUri.isNullOrBlank()) {
            ClientRegistrations.fromIssuerLocation(config.issuerUri!!)
                .registrationId(config.registrationId)
        }else{
            ClientRegistration.withRegistrationId(config.registrationId)
                .authorizationUri(config.authorizationUri)
                .tokenUri(config.tokenUri!!)
                .userInfoUri(config.userInfoUri)
                .jwkSetUri(config.jwkSetUri)
        }

        return builder
            .clientId(config.clientId)
            .clientSecret(config.clientSecret)
            .clientName(config.clientName)
            .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
            .redirectUri("{baseUrl}/login/oauth/code/{registrationId}")
            .scope(config.scopes.split(","))
            .userNameAttributeName(config.userNameAttributes)
            .build()
    }
}
