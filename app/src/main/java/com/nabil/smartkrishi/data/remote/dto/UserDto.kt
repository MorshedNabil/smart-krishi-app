package com.nabil.smartkrishi.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * User DTOs representing user profile requests and responses.
 */
@Serializable
data class UserResponseDto(
    @SerialName("user")
    val user: UserDto?
)

@Serializable
data class UserDto(
    @SerialName("id")
    val id: Int?,

    @SerialName("phone_number")
    val phoneNumber: String?,

    @SerialName("first_name")
    val firstName: String?,

    @SerialName("last_name")
    val lastName: String?,

    @SerialName("role")
    val role: String?,

    @SerialName("profile_image")
    val profileImage: String?,

    @SerialName("village_id")
    val villageId: Int?,

    @SerialName("created_at")
    val createdAt: String?,

    @SerialName("updated_at")
    val updatedAt: String?
)
