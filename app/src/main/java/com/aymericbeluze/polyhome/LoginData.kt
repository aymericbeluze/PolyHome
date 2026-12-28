package com.aymericbeluze.polyhome

data class LoginData(
    val login: String,
    val password: String
)

data class LoginResponse(
    val token: String
)