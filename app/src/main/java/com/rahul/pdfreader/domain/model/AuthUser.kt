package com.rahul.pdfreader.domain.model

data class AuthUser(
    val uid: String,
    val name: String?,
    val email: String?,
    val photoUrl: String?
)