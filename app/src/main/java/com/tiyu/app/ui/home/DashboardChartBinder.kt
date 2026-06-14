package com.tiyu.app.ui.home

import android.graphics.Color
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import java.util.Locale

object DashboardChartBinder {

    private const val DISTANCE_GOAL_KM = 5.0

    fun bindDistancePieChart(chart: PieChart, distanceKm: Double) {
        chart.description.isEnabled = false
        chart.setDrawEntryLabels(false)
        chart.legend.isEnabled = false
        chart.setHoleColor(Color.TRANSPARENT)
        chart.setTransparentCircleColor(Color.TRANSPARENT)
        chart.holeRadius = 58f
        chart.transparentCircleRadius = 62f
        chart.setTouchEnabled(false)

        val completed = distanceKm.coerceAtMost(DISTANCE_GOAL_KM).toFloat()
        val remaining = (DISTANCE_GOAL_KM - distanceKm).coerceAtLeast(0.0).toFloat()
        val entries = mutableListOf(PieEntry(completed, ""))
        if (remaining > 0f) {
            entries.add(PieEntry(remaining, ""))
        }

        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(Color.parseColor("#C63A36"), Color.parseColor("#D9D9D9"))
            setDrawValues(false)
        }

        chart.data = PieData(dataSet)
        chart.centerText = String.format(Locale.US, "%.1f km", distanceKm)
        chart.setCenterTextSize(16f)
        chart.setCenterTextColor(Color.parseColor("#1F1B1A"))
        chart.invalidate()
    }

    fun bindPushUpsBarChart(chart: BarChart, todayPushUps: Int, recentRepetitions: List<Int>) {
        chart.description.isEnabled = false
        chart.legend.isEnabled = false
        chart.axisRight.isEnabled = false
        chart.setTouchEnabled(false)
        chart.setFitBars(true)

        val values = if (recentRepetitions.isEmpty()) {
            listOf(todayPushUps.coerceAtLeast(0))
        } else {
            recentRepetitions
        }

        val entries = values.mapIndexed { index, value ->
            BarEntry(index.toFloat(), value.toFloat())
        }

        val labels = if (recentRepetitions.isEmpty()) {
            listOf("Hoy")
        } else {
            recentRepetitions.indices.map { "S${it + 1}" }
        }

        val dataSet = BarDataSet(entries, "").apply {
            color = Color.parseColor("#C63A36")
            valueTextColor = Color.parseColor("#1F1B1A")
            valueTextSize = 10f
        }

        chart.data = BarData(dataSet).apply { barWidth = 0.55f }
        chart.xAxis.apply {
            position = XAxis.XAxisPosition.BOTTOM
            setDrawGridLines(false)
            granularity = 1f
            textColor = Color.parseColor("#555555")
            valueFormatter = IndexAxisValueFormatter(labels)
        }
        chart.axisLeft.apply {
            setDrawGridLines(false)
            axisMinimum = 0f
            textColor = Color.parseColor("#555555")
        }
        chart.invalidate()
    }
}
