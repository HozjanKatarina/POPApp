package hr.foi.air.geoutilis

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

class DistanceUtils {
    fun distanceInKm(from: SimpleLocation, to: SimpleLocation): Double {
        val earthRadiusKm = 6371.0

        val dLat = Math.toRadians(to.latitude - from.latitude)
        val dLon = Math.toRadians(to.longitude - from.longitude)

        val lat1 = Math.toRadians(from.latitude)
        val lat2 = Math.toRadians(to.latitude)

        val a = sin(dLat / 2).pow(2.0) +
                sin(dLon / 2).pow(2.0) * cos(lat1) * cos(lat2)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))

        return earthRadiusKm * c
    }

    fun formatDistance(km: Double): String =
        if (km < 1) "${(km * 1000).toInt()} m"
        else String.format("%.1f km", km)
}