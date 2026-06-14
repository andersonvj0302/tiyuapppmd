package com.tiyu.app.domain.model

data class AuthResult(
    val success: Boolean,
    val message: String,
    val userId: Long? = null
)
