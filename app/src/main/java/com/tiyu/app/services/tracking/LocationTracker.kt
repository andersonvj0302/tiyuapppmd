package com.tiyu.app.services.tracking

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.os.Looper
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

class LocationTracker(
    private val context: Context,
    private val onUpdate: (totalDistanceKm: Double, speedMs: Float) -> Unit
) {
    private val fusedClient = LocationServices.getFusedLocationProviderClient(context)
    private var lastLocation: Location? = null
    private var totalDistanceMeters = 0.0

    private val callback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            val location = result.lastLocation ?: return
            lastLocation?.let { previous ->
                totalDistanceMeters += previous.distanceTo(location).coerceAtLeast(0f)
            }
            lastLocation = location
            onUpdate(totalDistanceMeters / 1000.0, location.speed.coerceAtLeast(0f))
        }
    }

    @SuppressLint("MissingPermission")
    fun start() {
        fusedClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                lastLocation = location
                onUpdate(0.0, location.speed.coerceAtLeast(0f))
            }
        }

        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 2000L)
            .setMinUpdateIntervalMillis(1000L)
            .setMinUpdateDistanceMeters(1f)
            .build()
        fusedClient.requestLocationUpdates(request, callback, Looper.getMainLooper())
    }

    fun stop() {
        fusedClient.removeLocationUpdates(callback)
        lastLocation = null
        totalDistanceMeters = 0.0
    }
}
