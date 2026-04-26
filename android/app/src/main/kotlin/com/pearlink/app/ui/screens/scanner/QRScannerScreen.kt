package com.pearlink.app.ui.screens.scanner

import android.Manifest
import android.content.pm.PackageManager
import android.view.HapticFeedbackConstants
import androidx.annotation.OptIn
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import com.pearlink.app.ui.components.GlassCard
import com.pearlink.app.ui.theme.*
import java.util.concurrent.Executors

@Composable
fun QRScannerScreen(
    onPairingStarted: () -> Unit,
    viewModel: QRScannerViewModel = hiltViewModel()
) {
    val scanState by viewModel.scanState.collectAsState()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val view = LocalView.current

    val hasCameraPermission = remember {
        ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
    }

    // Navigate on success after delay
    LaunchedEffect(scanState) {
        if (scanState is ScanState.Success) {
            view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
            kotlinx.coroutines.delay(2000)
            onPairingStarted()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Camera preview
        if (hasCameraPermission) {
            CameraPreview(
                onBarcodeDetected = { barcode ->
                    barcode.rawValue?.let { viewModel.onQRCodeDetected(it) }
                }
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DarkBackground),
                contentAlignment = Alignment.Center
            ) {
                Text("Camera permission required", color = TextMuted)
            }
        }

        // Dark vignette overlay with cutout for scan area
        ScanOverlay(isSuccess = scanState is ScanState.Success)

        // Animated scan line
        if (scanState is ScanState.Scanning || scanState is ScanState.Connecting) {
            ScanLaserLine()
        }

        // Top instruction bar
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Scan QR Code",
                style = MaterialTheme.typography.headlineSmall.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "On your Linux terminal, run: pearlink pair",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.White.copy(alpha = 0.7f)
                ),
                textAlign = TextAlign.Center
            )
        }

        // Bottom feedback panel
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(
                visible = scanState is ScanState.Success,
                enter = scaleIn() + fadeIn()
            ) {
                val payload = (scanState as? ScanState.Success)?.payload
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = StatusConnected,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                "Device Found!",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    color = StatusConnected,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                payload?.deviceName ?: "Linux PC",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = PearLime,
                        trackColor = DarkSurfaceVariant
                    )
                }
            }

            AnimatedVisibility(
                visible = scanState is ScanState.Error,
                enter = slideInVertically { 40 } + fadeIn()
            ) {
                val error = (scanState as? ScanState.Error)?.message
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.ErrorOutline,
                            contentDescription = null,
                            tint = StatusDisconnected,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Scan Failed",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = StatusDisconnected,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                            Text(
                                error ?: "Try again",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                            )
                        }
                        TextButton(onClick = { viewModel.resetScanner() }) {
                            Text("Retry", color = PearLime)
                        }
                    }
                }
            }

            if (scanState is ScanState.Scanning) {
                Spacer(Modifier.height(20.dp))
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "🔒 End-to-end encrypted pairing",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            AnimatedVisibility(
                visible = scanState is ScanState.Connecting,
                enter = slideInVertically { 40 } + fadeIn()
            ) {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = PearLime,
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                "Connecting...",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = PearLime,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                            Text(
                                "Exchanging certificates with Linux PC",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Live camera preview with ML Kit barcode detection.
 */
@OptIn(ExperimentalGetImage::class)
@Composable
private fun CameraPreview(
    onBarcodeDetected: (Barcode) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val executor = remember { Executors.newSingleThreadExecutor() }

    AndroidView(
        factory = { ctx ->
            val previewView = PreviewView(ctx).apply {
                scaleType = PreviewView.ScaleType.FILL_CENTER
            }

            val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
            cameraProviderFuture.addListener({
                val cameraProvider = cameraProviderFuture.get()

                val preview = Preview.Builder()
                    .build()
                    .also { it.surfaceProvider = previewView.surfaceProvider }

                val barcodeScanner = BarcodeScanning.getClient()

                val analysis = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .build()
                    .also { imageAnalysis ->
                        imageAnalysis.setAnalyzer(executor) { imageProxy ->
                            val mediaImage = imageProxy.image
                            if (mediaImage != null) {
                                val inputImage = InputImage.fromMediaImage(
                                    mediaImage,
                                    imageProxy.imageInfo.rotationDegrees
                                )
                                barcodeScanner.process(inputImage)
                                    .addOnSuccessListener { barcodes ->
                                        barcodes.firstOrNull()?.let { barcode ->
                                            onBarcodeDetected(barcode)
                                        }
                                    }
                                    .addOnCompleteListener {
                                        imageProxy.close()
                                    }
                            } else {
                                imageProxy.close()
                            }
                        }
                    }

                try {
                    cameraProvider.unbindAll()
                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        CameraSelector.DEFAULT_BACK_CAMERA,
                        preview,
                        analysis
                    )
                } catch (e: Exception) {
                    // Camera binding failed
                }
            }, ContextCompat.getMainExecutor(ctx))

            previewView
        },
        modifier = Modifier.fillMaxSize()
    )
}

/**
 * Dark overlay with transparent scan window cutout — Paytm style.
 */
@Composable
private fun ScanOverlay(isSuccess: Boolean) {
    val borderColor by animateColorAsState(
        targetValue = if (isSuccess) StatusConnected else PearLime,
        animationSpec = tween(300),
        label = "borderColor"
    )

    val cornerLength = 30f
    val cornerStroke = 4f

    Canvas(modifier = Modifier.fillMaxSize()) {
        val scanSize = size.width * 0.65f
        val left = (size.width - scanSize) / 2
        val top = (size.height - scanSize) / 2.5f

        val scanRect = Rect(left, top, left + scanSize, top + scanSize)

        // Dark overlay around scan window
        val path = Path().apply {
            addRect(Rect(0f, 0f, size.width, size.height))
            addRoundRect(
                androidx.compose.ui.geometry.RoundRect(scanRect, CornerRadius(20f))
            )
            fillType = PathFillType.EvenOdd
        }
        drawPath(path, Color.Black.copy(alpha = 0.7f))

        // Subtle border around scan window
        drawRoundRect(
            color = borderColor.copy(alpha = 0.3f),
            topLeft = Offset(scanRect.left, scanRect.top),
            size = Size(scanRect.width, scanRect.height),
            cornerRadius = CornerRadius(20f),
            style = Stroke(1f)
        )

        // Animated corner brackets (L-shapes)
        val color = borderColor

        // Top-left
        drawLine(color, Offset(scanRect.left, scanRect.top + cornerLength), Offset(scanRect.left, scanRect.top + 10), cornerStroke, StrokeCap.Round)
        drawLine(color, Offset(scanRect.left+ 10, scanRect.top), Offset(scanRect.left + cornerLength, scanRect.top), cornerStroke, StrokeCap.Round)

        // Top-right
        drawLine(color, Offset(scanRect.right, scanRect.top + cornerLength), Offset(scanRect.right, scanRect.top + 10), cornerStroke, StrokeCap.Round)
        drawLine(color, Offset(scanRect.right - 10, scanRect.top), Offset(scanRect.right - cornerLength, scanRect.top), cornerStroke, StrokeCap.Round)

        // Bottom-left
        drawLine(color, Offset(scanRect.left, scanRect.bottom - cornerLength), Offset(scanRect.left, scanRect.bottom - 10), cornerStroke, StrokeCap.Round)
        drawLine(color, Offset(scanRect.left + 10, scanRect.bottom), Offset(scanRect.left + cornerLength, scanRect.bottom), cornerStroke, StrokeCap.Round)

        // Bottom-right
        drawLine(color, Offset(scanRect.right, scanRect.bottom - cornerLength), Offset(scanRect.right, scanRect.bottom - 10), cornerStroke, StrokeCap.Round)
        drawLine(color, Offset(scanRect.right - 10, scanRect.bottom), Offset(scanRect.right - cornerLength, scanRect.bottom), cornerStroke, StrokeCap.Round)
    }
}

/**
 * Animated vertical scan line that sweeps through the scan window — like Paytm.
 */
@Composable
private fun ScanLaserLine() {
    val infiniteTransition = rememberInfiniteTransition(label = "laser")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(2500, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "laserProgress"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val scanSize = size.width * 0.65f
        val left = (size.width - scanSize) / 2
        val top = (size.height - scanSize) / 2.5f
        val lineY = top + (scanSize * progress)

        // Glow behind the line
        drawLine(
            brush = Brush.horizontalGradient(
                colors = listOf(
                    Color.Transparent,
                    PearLime.copy(alpha = 0.15f),
                    PearLime.copy(alpha = 0.3f),
                    PearLime.copy(alpha = 0.15f),
                    Color.Transparent
                ),
                startX = left,
                endX = left + scanSize
            ),
            start = Offset(left + 10, lineY),
            end = Offset(left + scanSize - 10, lineY),
            strokeWidth = 16f,
            cap = StrokeCap.Round
        )

        // Sharp laser line
        drawLine(
            brush = Brush.horizontalGradient(
                colors = listOf(
                    Color.Transparent,
                    PearLime.copy(alpha = 0.8f),
                    PearLime,
                    PearLime.copy(alpha = 0.8f),
                    Color.Transparent
                ),
                startX = left,
                endX = left + scanSize
            ),
            start = Offset(left + 10, lineY),
            end = Offset(left + scanSize - 10, lineY),
            strokeWidth = 2f,
            cap = StrokeCap.Round
        )
    }
}
