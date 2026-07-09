package org.animefoda.authorizationservice.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.animefoda.sharedcore.entity.SerialEntity
import java.time.LocalDateTime

@Entity
@Table(name = "user_social_login")
data class UserSocialLoginEntity(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: AuthUserEntity,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    val provider: IdentityProviderConfigEntity,

    @Column(nullable = false)
    val providerUserId: String,

    @Column(nullable = false, updatable = false)
    val linkedAt: LocalDateTime = LocalDateTime.now(),
): SerialEntity()