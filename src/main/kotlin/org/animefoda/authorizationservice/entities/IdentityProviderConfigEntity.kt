package org.animefoda.authorizationservice.entities

import jakarta.persistence.*
import org.animefoda.sharedcore.entity.SerialEntity

@Entity
@Table(name = "identity_providers")
data class IdentityProviderConfigEntity(
    @Column(nullable = false, unique = true)
    var registrationId: String,

    @Column(nullable = false)
    var clientName: String,

    @Column(nullable = false)
    var clientId: String,

    @Column(nullable = false)
    var clientSecret: String,

    @Column(name = "issuer_uri")
    var issuerUri: String? = null,

    @Column(name = "authorization_uri")
    var authorizationUri: String? = null,

    @Column
    var tokenUri: String? = null,

    @Column
    var userInfoUri: String? = null,

    @Column
    var jwkSetUri: String? = null,

    @Column
    var userNameAttributes: String? = "sub",

    @Column
    var scopes: String = "openid,profile,email",

    @Column(nullable = false)
    var active: Boolean = true
): SerialEntity()