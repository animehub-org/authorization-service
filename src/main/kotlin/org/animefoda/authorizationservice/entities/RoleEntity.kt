package org.animefoda.authorizationservice.entities

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.animefoda.sharedcore.entity.SerialEntity

@Entity
@Table(name = "roles")
data class RoleEntity(
    @Column(nullable = false, unique = true)
    var name: String,

    @Column(nullable = false)
    var priority: Int = 0,

    @ManyToMany(cascade = [(CascadeType.MERGE)], fetch = FetchType.EAGER)
    @JoinTable(
        name = "role_permissions",
        joinColumns = [JoinColumn(name = "role_id", referencedColumnName = "id")],
        inverseJoinColumns = [JoinColumn(name = "permission_id", referencedColumnName = "id")]
    )
    var permissions: MutableSet<PermissionEntity> = mutableSetOf(),
): SerialEntity() {
}