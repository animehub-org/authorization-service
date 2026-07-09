package org.animefoda.authorizationservice.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.animefoda.sharedcore.entity.SerialEntity

@Entity
@Table(name = "permissions")
data class PermissionEntity(
    @Column(nullable = false, unique = true, updatable = false)
    val name: String,
): SerialEntity() {
}