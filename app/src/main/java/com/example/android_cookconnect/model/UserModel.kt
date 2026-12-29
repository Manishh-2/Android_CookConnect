package com.example.android_cookconnect.model

data class UserModel(
    var id: String = "",
    var fullName: String = "",
    var email: String = "",
    var location: String = "",
    var bio: String = "",
    var profileImageUrl: String = ""
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "fullName" to fullName,
            "location" to location,
            "bio" to bio,
            "profileImageUrl" to profileImageUrl
        )
    }
}
