package com.tiyu.app.services.report.api

import com.google.gson.annotations.SerializedName

data class SendGridMailRequest(
    @SerializedName("personalizations") val personalizations: List<SendGridPersonalization>,
    @SerializedName("from") val from: SendGridEmailAddress,
    @SerializedName("subject") val subject: String,
    @SerializedName("content") val content: List<SendGridContent>,
    @SerializedName("attachments") val attachments: List<SendGridAttachment>? = null
)

data class SendGridPersonalization(
    @SerializedName("to") val to: List<SendGridEmailAddress>
)

data class SendGridEmailAddress(
    @SerializedName("email") val email: String
)

data class SendGridContent(
    @SerializedName("type") val type: String,
    @SerializedName("value") val value: String
)

data class SendGridAttachment(
    @SerializedName("content") val content: String,
    @SerializedName("type") val type: String,
    @SerializedName("filename") val filename: String
)
