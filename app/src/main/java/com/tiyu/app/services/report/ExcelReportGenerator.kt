package com.tiyu.app.services.report

import android.content.Context
import com.tiyu.app.data.local.entity.TrainingSessionEntity
import java.io.File
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

class ExcelReportGenerator(private val context: Context) {

    fun generate(userId: Long, date: LocalDate, sessions: List<TrainingSessionEntity>): File {
        val reportsDir = File(context.filesDir, "reports").apply { mkdirs() }
        val fileName = "reporte_tiyu_${date}_u$userId.xls"
        val file = File(reportsDir, fileName)

        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss", Locale("es", "SV"))
        val rows = buildString {
            appendLine("""<?xml version="1.0" encoding="UTF-8"?>""")
            appendLine("""<?mso-application progid="Excel.Sheet"?>""")
            appendLine(
                """<Workbook xmlns="urn:schemas-microsoft-com:office:spreadsheet" """ +
                    """xmlns:ss="urn:schemas-microsoft-com:office:spreadsheet">"""
            )
            appendLine("<Worksheet ss:Name=\"Reporte\">")
            appendLine("<Table>")
            appendRow(
                "Hora de inicio",
                "Tipo de Actividad",
                "Distancia GPS (km)",
                "Repeticiones de Flexiones",
                "Movimiento promedio Acelerometro",
                "Duracion (min)"
            )
            if (sessions.isEmpty()) {
                appendRow("Sin actividades", "-", "0", "0", "0", "0")
            } else {
                sessions.forEach { session ->
                    val startTime = if (session.startTimeEpochMs > 0L) {
                        Instant.ofEpochMilli(session.startTimeEpochMs)
                            .atZone(ZoneId.systemDefault())
                            .format(timeFormatter)
                    } else {
                        "-"
                    }
                    appendRow(
                        startTime,
                        session.title,
                        String.format(Locale.US, "%.2f", session.distanceKm),
                        session.repetitions.toString(),
                        String.format(Locale.US, "%.2f", session.motionAverage),
                        session.durationMinutes.toString()
                    )
                }
            }
            appendLine("</Table>")
            appendLine("</Worksheet>")
            appendLine("</Workbook>")
        }

        file.writeText(rows, Charsets.UTF_8)
        return file
    }

    private fun StringBuilder.appendRow(vararg cells: String) {
        appendLine("<Row>")
        cells.forEach { cell ->
            append("""<Cell><Data ss:Type="String">${escapeXml(cell)}</Data></Cell>""")
        }
        appendLine()
        appendLine("</Row>")
    }

    private fun escapeXml(value: String): String {
        return value
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
    }
}
