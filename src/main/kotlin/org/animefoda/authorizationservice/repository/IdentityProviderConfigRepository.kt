package org.animefoda.authorizationservice.repository

import org.animefoda.authorizationservice.entities.IdentityProviderConfigEntity
import org.springframework.data.jpa.repository.JpaRepository

interface IdentityProviderConfigRepository: JpaRepository<IdentityProviderConfigEntity, Long> {
    fun findByRegistrationIdAndActiveTrue(registrationId: String, active: Boolean = true): IdentityProviderConfigEntity?
}