package org.animefoda.authorizationservice.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import org.animefoda.sharedcore.entity.UuidEntity

@Entity
@Table(name = "user")
class AuthUser: UuidEntity(){
    @Column(unique = true, nullable = false)
    val email: String? = null

    @Column(unique = true, nullable = false)
    val username: String? = null

    @Column(nullable = false)
    var active: Boolean = true
}