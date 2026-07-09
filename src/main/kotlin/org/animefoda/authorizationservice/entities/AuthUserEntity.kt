package org.animefoda.authorizationservice.entities

import jakarta.persistence.*
import org.animefoda.sharedcore.entity.UuidEntity

@Entity
@Table(name = "users")
class AuthUserEntity(
    @Column(unique = true, nullable = false)
    var email: String? = null,

    @Column(unique = true, nullable = false)
    var username: String? = null,

    @Column(nullable = false)
    var active: Boolean = true,

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = [JoinColumn(name = "user_id", referencedColumnName = "id")],
        inverseJoinColumns = [JoinColumn(name = "role_id", referencedColumnName = "id")]
    )
    var roles: MutableSet<RoleEntity> = mutableSetOf(),
): UuidEntity()