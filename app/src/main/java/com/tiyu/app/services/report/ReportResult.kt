package com.tiyu.app.services.report

import java.io.File

sealed class ReportResult {
    abstract val message: String

    data class Success(
        val file: File,
        val emailSent: Boolean,
        override val message: String
    ) : ReportResult()

    data class Skipped(override val message: String) : ReportResult()

    data class Error(override val message: String) : ReportResult()
}
