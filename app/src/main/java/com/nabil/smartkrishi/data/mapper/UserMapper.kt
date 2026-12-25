package com.nabil.smartkrishi.data.mapper

import com.nabil.smartkrishi.data.local.entity.UserEntity
import com.nabil.smartkrishi.data.remote.dto.UserDto
import com.nabil.smartkrishi.domain.model.User

/**
 * Mapper from UserDto to UserEntity.
 */
fun UserDto.toEntity(): UserEntity {
    val fName = firstName ?: ""
    val lName = lastName ?: ""

    return UserEntity(
        serverId = id,
        firstName = fName,
        lastName = lName,
        phone = phoneNumber ?: "",
        lastLogin = updatedAt,
        dateJoined = createdAt,
        role = role ?: "user",
        profileImage = profileImage,
        villageId = villageId
    )
}

/**
 * Mapper from UserDto to Domain Model User.
 */
fun UserDto.toDomain(): User {
    val fName = firstName ?: ""
    val lName = lastName ?: ""

    return User(
        serverId = id,
        firstName = fName,
        lastName = lName,
        phone = phoneNumber ?: "",
        lastLogin = updatedAt,
        dateJoined = createdAt,
        role = role ?: "user",
        profileImage = profileImage,
        villageId = villageId
    )
}
