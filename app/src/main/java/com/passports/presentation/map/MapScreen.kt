package com.passports.presentation.map

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color as AndroidColor
import android.graphics.Paint
import android.graphics.Rect
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.passports.data.local.entity.PlaceWithPin
import com.passports.domain.model.Rarity
import org.maplibre.android.annotations.IconFactory
import org.maplibre.android.annotations.MarkerOptions
import org.maplibre.android.geometry.LatLng
import java.io.File

@SuppressLint("MissingPermission")
@Composable
fun MapScreen(
    places: List<PlaceWithPin>,
    onPlaceClick: (PlaceWithPin) -> Unit,
    onCameraClick: () -> Unit,
    onDropTestPin: (Double, Double) -> Unit,
    showLottieOverlay: Boolean,
    unlockedRarity: Rarity?,
    onOverlayDismissed: () -> Unit
) {
    val context = LocalContext.current
    val locationClient = LocationServices.getFusedLocationProviderClient(context)

    Box(modifier = Modifier.fillMaxSize()) {
        MapLibreMap(
            modifier = Modifier.fillMaxSize(),
            center = LatLng(9.9312, 76.2673),
            zoom = 15.0,
            update = { map ->
                map.clear()
                val iconFactory = IconFactory.getInstance(context)
                places.forEach { item ->
                    val place = item.place
                    val pin = item.pin
                    val markerOptions = MarkerOptions()
                        .position(LatLng(place.lat, place.lon))
                        .title(place.name)
                        .snippet(if (place.isUnlocked) 
                            "Unlocked - Click to view" 
                        else 
                            "Locked - Get within ${place.triggerRadius}m")
                    
                    if (place.isUnlocked && pin != null) {
                        val imgFile = File(pin.localPhotoPath)
                        if (imgFile.exists()) {
                            val originalBitmap = BitmapFactory.decodeFile(imgFile.absolutePath)
                            if (originalBitmap != null) {
                                val circularBitmap = getCircularBitmapWithBorder(originalBitmap, 120)
                                markerOptions.icon(iconFactory.fromBitmap(circularBitmap))
                            }
                        }
                    } else {
                        // Ensure there's at least a default marker for locked places
                        markerOptions.icon(iconFactory.defaultMarker())
                    }

                    map.addMarker(markerOptions)
                }
                
                map.setOnMarkerClickListener { m ->
                    val clickedPlace = places.find { it.place.name == m.title }
                    clickedPlace?.let { onPlaceClick(it) }
                    false // Return false to show info window
                }
            }
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmallFloatingActionButton(
                onClick = {
                    locationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                        .addOnSuccessListener { loc ->
                            if (loc != null) {
                                onDropTestPin(loc.latitude, loc.longitude)
                            } else {
                                Toast.makeText(context, "Location not found. Enable GPS!", Toast.LENGTH_SHORT).show()
                            }
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Location error: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                },
                containerColor = Color.Yellow
            ) {
                Icon(Icons.Default.AddLocation, contentDescription = "Add Test POI")
            }

            FloatingActionButton(
                onClick = onCameraClick,
                modifier = Modifier.size(64.dp),
                containerColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Open Camera",
                    tint = Color.Black
                )
            }
        }

        if (showLottieOverlay && unlockedRarity != null) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.Black.copy(alpha = 0.7f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${unlockedRarity.name} STAMP UNLOCKED!",
                            color = Color.Yellow,
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Text(
                            text = "+${unlockedRarity.xp} XP",
                            color = Color.White,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            
            LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(4000)
                onOverlayDismissed()
            }
        }
    }
}

private fun getCircularBitmapWithBorder(bitmap: Bitmap, size: Int): Bitmap {
    val output = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(output)
    
    val color = AndroidColor.WHITE
    val paint = Paint()
    val rect = Rect(0, 0, size, size)
    
    paint.isAntiAlias = true
    canvas.drawARGB(0, 0, 0, 0)
    paint.color = color
    
    canvas.drawCircle(size / 2f, size / 2f, size / 2f, paint)
    
    paint.xfermode = android.graphics.PorterDuffXfermode(android.graphics.PorterDuff.Mode.SRC_IN)
    
    val sourceSize = Math.min(bitmap.width, bitmap.height)
    val srcRect = Rect(
        (bitmap.width - sourceSize) / 2,
        (bitmap.height - sourceSize) / 2,
        (bitmap.width + sourceSize) / 2,
        (bitmap.height + sourceSize) / 2
    )
    
    canvas.drawBitmap(bitmap, srcRect, rect, paint)
    
    paint.xfermode = null
    paint.style = Paint.Style.STROKE
    paint.color = AndroidColor.DKGRAY
    paint.strokeWidth = 4f
    canvas.drawCircle(size / 2f, size / 2f, (size / 2f) - 2, paint)
    
    return output
}
