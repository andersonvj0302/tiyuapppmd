package com.tiyu.app.services.report.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface SendGridApi {
    @POST("v3/mail/send")
    suspend fun sendMail(
        @Header("Authorization") authorization: String,
        @Body body: SendGridMailRequest
    ): Response<Unit>
}
