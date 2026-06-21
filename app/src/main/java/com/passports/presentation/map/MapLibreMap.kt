package com.passports.presentation.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import org.maplibre.android.MapLibre
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.MapLibreMap as MapLibreMapObject
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng

@Composable
fun MapLibreMap(
    modifier: Modifier = Modifier,
    center: LatLng = LatLng(9.9312, 76.2673),
    zoom: Double = 12.0,
    update: (MapLibreMapObject) -> Unit = {}
) {
    val context = LocalContext.current
    
    // Initialize MapLibre
    MapLibre.getInstance(context)

    val mapView = remember {
        MapView(context).apply {
            getMapAsync { map ->
                map.cameraPosition = CameraPosition.Builder()
                    .target(center)
                    .zoom(zoom)
                    .build()
                
                // Using a more detailed free style (OpenFreeMap Liberty)
                // This style contains much more geometry (roads, buildings, etc.)
                map.setStyle("https://tiles.openfreemap.org/styles/liberty") { style ->
                    // Hide labels except for POIs
                    style.layers.forEach { layer ->
                        if (layer is org.maplibre.android.style.layers.SymbolLayer) {
                            val id = layer.id.lowercase()
                            // We want to keep POI labels and icons.
                            // Common keywords for POI layers in various styles:
                            val isAllowed = id.contains("poi") || 
                                       id.contains("amenity") || 
                                       id.contains("landmark") ||
                                       id.contains("station") ||
                                       id.contains("park") ||
                                       id.contains("marker") ||
                                       id.contains("attraction") ||
                                       id.contains("viewpoint") ||
                                       id.contains("museum")
                            
                            // If it's a SymbolLayer (labels/icons) and NOT allowed, hide it
                            if (!isAllowed) {
                                layer.setProperties(
                                    org.maplibre.android.style.layers.PropertyFactory.visibility(
                                        org.maplibre.android.style.layers.Property.NONE
                                    )
                                )
                            }
                        }
                    }
                    update(map)
                }
            }
        }
    }

    // Lifecycle handling
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                Lifecycle.Event.ON_STOP -> mapView.onStop()
                Lifecycle.Event.ON_DESTROY -> mapView.onDestroy()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { mapView },
        update = {
            it.getMapAsync { map ->
                // Only trigger update if style is fully loaded
                if (map.style?.isFullyLoaded == true) {
                    update(map)
                }
            }
        }
    )
}
