package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Product
import com.example.data.model.Designer

@Composable
fun FashionItemPhoto(
    product: Product,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFEFECE5)) // Light stone background fabric
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            when (product.id) {
                "p1" -> {
                    // ---- Zola Voluminous Linen Dress (Sarah Diouf, Senegal) ----
                    // Black base linen, radial lines and abstract hand-painted strokes
                    val brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF1F1F1F), Color(0xFF0F0F0F)),
                        center = Offset(width / 2, height / 2),
                        radius = width * 0.7f
                    )
                    drawRect(brush = brush, size = size)

                    // Draw abstract voluminous sleeves (two large overlapping curves)
                    val sleevePath = Path().apply {
                        moveTo(width * 0.15f, height * 0.5f)
                        quadraticTo(width * 0.35f, height * 0.1f, width * 0.5f, height * 0.35f)
                        quadraticTo(width * 0.65f, height * 0.1f, width * 0.85f, height * 0.5f)
                        quadraticTo(width * 0.5f, height * 0.95f, width * 0.15f, height * 0.5f)
                    }
                    drawPath(
                        path = sleevePath,
                        color = Color(0xFFC1502E), // Terracotta clay overlay
                        alpha = 0.85f
                    )

                    // Draw abstract hand-painted brush strokes in off-white
                    drawArc(
                        color = Color(0xFFFCFAF6),
                        startAngle = 45f,
                        sweepAngle = 90f,
                        useCenter = false,
                        style = Stroke(width = 8f),
                        topLeft = Offset(width * 0.3f, height * 0.25f),
                        size = Size(width * 0.4f, height * 0.4f)
                    )
                    drawArc(
                        color = Color(0xFFFCFAF6),
                        startAngle = 180f,
                        sweepAngle = 60f,
                        useCenter = false,
                        style = Stroke(width = 4f),
                        topLeft = Offset(width * 0.25f, height * 0.2f),
                        size = Size(width * 0.5f, height * 0.5f)
                    )

                    // Straight lines representing pleated longlines
                    drawLine(
                        color = Color(0xFFFCFAF6),
                        start = Offset(width * 0.5f, height * 0.35f),
                        end = Offset(width * 0.5f, height * 0.8f),
                        strokeWidth = 6f
                    )
                    drawLine(
                        color = Color(0xFFFCFAF6),
                        start = Offset(width * 0.45f, height * 0.4f),
                        end = Offset(width * 0.42f, height * 0.75f),
                        strokeWidth = 4f
                    )
                    drawLine(
                        color = Color(0xFFFCFAF6),
                        start = Offset(width * 0.55f, height * 0.4f),
                        end = Offset(width * 0.58f, height * 0.75f),
                        strokeWidth = 4f
                    )
                }

                "p2" -> {
                    // ---- Kente Silk Tiered Gala Gown (Christie Brown, Ghana) ----
                    // Energetic color grids mirroring traditional Kente weaves (gold, emerald, orange)
                    val bgBrush = Brush.linearGradient(
                        colors = listOf(Color(0xFFE26B22), Color(0xFFECAB11)),
                        start = Offset(0f, 0f),
                        end = Offset(width, height)
                    )
                    drawRect(brush = bgBrush, size = size)

                    // Draw tiered silk organza dark ruffles path
                    val rufflePath = Path().apply {
                        moveTo(0f, height * 0.45f)
                        lineTo(width, height * 0.4f)
                        lineTo(width, height)
                        lineTo(0f, height)
                        close()
                    }
                    drawPath(
                        path = rufflePath,
                        color = Color(0xFF1E1B18), // Black translucent silk tier
                        alpha = 0.9f
                    )

                    // Overlay Kente weave geometric bars
                    val blockWidth = width * 0.12f
                    val blockHeight = height * 0.08f
                    val colors = listOf(Color(0xFF2C4C38), Color(0xFFE26B22), Color(0xFFECAB11), Color(0xFF882B29))

                    for (i in 0..7) {
                        for (j in 0..4) {
                            if ((i + j) % 2 == 0) {
                                drawRoundRect(
                                    color = colors[(i + j) % colors.size],
                                    topLeft = Offset(i * blockWidth + 10f, j * blockHeight + 15f),
                                    size = Size(blockWidth - 10f, blockHeight - 10f),
                                    cornerRadius = CornerRadius(4f)
                                )
                            }
                        }
                    }

                    // Elegant bodice sash outline
                    drawLine(
                        color = Color.White,
                        start = Offset(width * 0.2f, height * 0.5f),
                        end = Offset(width * 0.8f, height * 0.75f),
                        strokeWidth = 10f
                    )
                }

                "p3" -> {
                    // ---- Sequin Ankara Midi Co-Ord (Lisa Folawiyo, Nigeria) ----
                    // Teal-mesh base Ankara print with custom sparkling circles representing sequins
                    val tealBrush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF0F5A5A), Color(0xFF0B3A3C))
                    )
                    drawRect(brush = tealBrush, size = size)

                    // Draw layered Ankara traditional organic circles
                    val colors = listOf(Color(0xFFC1502E), Color(0xFFD49E35), Color(0xFFFCFAF6))
                    for (x in 30..(width.toInt() - 30) step 80) {
                        for (y in 30..(height.toInt() - 30) step 80) {
                            drawCircle(
                                color = colors[((x + y) / 10) % colors.size].copy(alpha = 0.7f),
                                radius = 24f,
                                center = Offset(x.toFloat(), y.toFloat())
                            )
                            // Smaller inner dot
                            drawCircle(
                                color = Color.White,
                                radius = 6f,
                                center = Offset(x.toFloat(), y.toFloat())
                            )
                        }
                    }

                    // Sequins sparkle effect! Drawn as small golden star crosses
                    val stars = listOf(
                        Offset(width * 0.3f, height * 0.2f),
                        Offset(width * 0.7f, height * 0.3f),
                        Offset(width * 0.4f, height * 0.65f),
                        Offset(width * 0.6f, height * 0.75f),
                        Offset(width * 0.2f, height * 0.5f),
                        Offset(width * 0.8f, height * 0.55f)
                    )
                    stars.forEach { center ->
                        // Draw vertical shine
                        drawLine(
                            color = Color(0xFFFFF0CA),
                            start = Offset(center.x, center.y - 18f),
                            end = Offset(center.x, center.y + 18f),
                            strokeWidth = 4f
                        )
                        // Draw horizontal shine
                        drawLine(
                            color = Color(0xFFFFF0CA),
                            start = Offset(center.x - 18f, center.y),
                            end = Offset(center.x + 18f, center.y),
                            strokeWidth = 4f
                        )
                        // Shiny dot center
                        drawCircle(
                            color = Color.White,
                            radius = 6f,
                            center = center
                        )
                    }
                }

                "p4" -> {
                    // ---- Adire Indigo Silk Shift Midi (Deola Sagoe, Nigeria) ----
                    // Deep indigo tie-dye circles and luxury silk waves
                    val indigoBrush = Brush.radialGradient(
                        colors = listOf(Color(0xFF2C4472), Color(0xFF0D1B3E)),
                        center = Offset(width / 2, height / 2),
                        radius = width * 0.8f
                    )
                    drawRect(brush = indigoBrush, size = size)

                    // Traditional tie-dye rings (Adire Eleko)
                    val circles = listOf(
                        Offset(width * 0.3f, height * 0.3f),
                        Offset(width * 0.7f, height * 0.7f),
                        Offset(width * 0.2f, height * 0.8f),
                        Offset(width * 0.8f, height * 0.2f),
                        Offset(width * 0.5f, height * 0.5f)
                    )
                    circles.forEach { center ->
                        // Loose outer ring
                        drawCircle(
                            color = Color(0xFF88A3DC).copy(alpha = 0.4f),
                            radius = 50f,
                            center = center,
                            style = Stroke(width = 6f)
                        )
                        // Loose inner ring
                        drawCircle(
                            color = Color(0xFFBACFFD).copy(alpha = 0.6f),
                            radius = 25f,
                            center = center,
                            style = Stroke(width = 4f)
                        )
                        drawCircle(
                            color = Color.White.copy(alpha = 0.8f),
                            radius = 6f,
                            center = center
                        )
                    }

                    // Diagonal smooth silk drapes lines
                    drawLine(
                        color = Color(0xFF10285F),
                        start = Offset(0f, height * 0.2f),
                        end = Offset(width, height * 0.6f),
                        strokeWidth = 14f
                    )
                    drawLine(
                        color = Color(0xFF4C6BB3).copy(alpha = 0.3f),
                        start = Offset(0f, height * 0.15f),
                        end = Offset(width, height * 0.55f),
                        strokeWidth = 8f
                    )
                }

                "p5" -> {
                    // ---- Safari Utility Linen Jumpsuit (Sarah Diouf, Senegal) ----
                    // Cream organic cotton sandstone with brass buckles
                    val sandBrush = Brush.linearGradient(
                        colors = listOf(Color(0xFFECE5D9), Color(0xFFDAD0BE))
                    )
                    drawRect(brush = sandBrush, size = size)

                    // Draw structured utility pockets blocks
                    drawRoundRect(
                        color = Color(0xFFBEB4A0),
                        topLeft = Offset(width * 0.15f, height * 0.2f),
                        size = Size(width * 0.32f, height * 0.2f),
                        cornerRadius = CornerRadius(12f)
                    )
                    drawRoundRect(
                        color = Color(0xFFBEB4A0),
                        topLeft = Offset(width * 0.53f, height * 0.2f),
                        size = Size(width * 0.32f, height * 0.2f),
                        cornerRadius = CornerRadius(12f)
                    )

                    // Center seams representing utility buttons panel
                    drawLine(
                        color = Color(0xFF9E927B),
                        start = Offset(width * 0.5f, 0f),
                        end = Offset(width * 0.5f, height),
                        strokeWidth = 6f
                    )

                    // Forged golden brass buckle loop right in middle belt area
                    drawCircle(
                        color = Color(0xFFD49E35), // Ochre belt buckle
                        radius = 28f,
                        center = Offset(width * 0.5f, height * 0.6f),
                        style = Stroke(width = 8f)
                    )
                    drawLine(
                        color = Color(0xFF5E5442),
                        start = Offset(width * 0.1f, height * 0.6f),
                        end = Offset(width * 0.9f, height * 0.6f),
                        strokeWidth = 12f
                    )
                }

                "p6" -> {
                    // ---- Flora Hand-Spun Cotton Robe (Sindiso Khumalo) ----
                    // Pink canvas with watercolor green leaves and floral dots
                    val washBrush = Brush.radialGradient(
                        colors = listOf(Color(0xFFFEE6E7), Color(0xFFF3CBCD)),
                        center = Offset(width / 2, height / 2),
                        radius = width * 0.7f
                    )
                    drawRect(brush = washBrush, size = size)

                    // Draw watercolor vines
                    val vine1 = Path().apply {
                        moveTo(width * 0.2f, height)
                        quadraticTo(width * 0.4f, height * 0.6f, width * 0.3f, height * 0.2f)
                    }
                    val vine2 = Path().apply {
                        moveTo(width * 0.8f, height)
                        quadraticTo(width * 0.6f, height * 0.5f, width * 0.75f, height * 0.1f)
                    }
                    drawPath(path = vine1, color = Color(0xFF3B684B), style = Stroke(width = 5f), alpha = 0.75f)
                    drawPath(path = vine2, color = Color(0xFF2C4C38), style = Stroke(width = 6f), alpha = 0.8f)

                    // Botanical leaves
                    val leafOffsets = listOf(
                        Offset(width * 0.28f, height * 0.7f),
                        Offset(width * 0.33f, height * 0.5f),
                        Offset(width * 0.3f, height * 0.3f),
                        Offset(width * 0.72f, height * 0.7f),
                        Offset(width * 0.68f, height * 0.45f),
                        Offset(width * 0.73f, height * 0.25f)
                    )
                    leafOffsets.forEach { pos ->
                        drawCircle(
                            color = Color(0xFF5C8B6C).copy(alpha = 0.8f),
                            radius = 16f,
                            center = pos
                        )
                        // Leaf spine
                        drawLine(
                            color = Color.White,
                            start = Offset(pos.x - 10f, pos.y + 10f),
                            end = Offset(pos.x + 10f, pos.y - 10f),
                            strokeWidth = 2f
                        )
                    }

                    // Pink/Crimson watercolor floral beads
                    drawCircle(color = Color(0xFFC1502E), radius = 10f, center = Offset(width * 0.4f, height * 0.4f))
                    drawCircle(color = Color(0xFFC1502E), radius = 8f, center = Offset(width * 0.55f, height * 0.2f))
                    drawCircle(color = Color(0xFFC1502E), radius = 12f, center = Offset(width * 0.6f, height * 0.65f))
                }

                "p7" -> {
                    // ---- Royal Aso-Oke Statement Dress (Deola Sagoe, Nigeria) ----
                    // Handwoven metallic-bronze & magenta overlapping lines
                    val bronzeBrush = Brush.linearGradient(
                        colors = listOf(Color(0xFF885A33), Color(0xFFD4A373)),
                        start = Offset(0f, 0f),
                        end = Offset(width, height)
                    )
                    drawRect(brush = bronzeBrush, size = size)

                    // Structural geometric origami panels (Komole style ruffles)
                    val panel1 = Path().apply {
                        moveTo(width * 0.1f, height * 0.1f)
                        lineTo(width * 0.9f, height * 0.4f)
                        lineTo(width * 0.5f, height * 0.7f)
                        close()
                    }
                    drawPath(path = panel1, color = Color(0xFF8C265A), alpha = 0.85f) // Deep Haute Magenta

                    val panel2 = Path().apply {
                        moveTo(width * 0.9f, height * 0.2f)
                        lineTo(width * 0.2f, height * 0.8f)
                        lineTo(width * 0.8f, height * 0.9f)
                        close()
                    }
                    drawPath(path = panel2, color = Color(0xFFC73D85).copy(alpha = 0.9f)) // Hot Royal Pink

                    // Draw golden thread woven ribbed lines (Aso-Oke weaving grid)
                    for (x in 20..(width.toInt() - 20) step 40) {
                        drawLine(
                            color = Color(0xFFFFF0C4).copy(alpha = 0.35f),
                            start = Offset(x.toFloat(), 0f),
                            end = Offset(x.toFloat(), height),
                            strokeWidth = 3f
                        )
                    }
                    for (y in 20..(height.toInt() - 20) step 40) {
                        drawLine(
                            color = Color(0xFFFFF0C4).copy(alpha = 0.25f),
                            start = Offset(0f, y.toFloat()),
                            end = Offset(width, y.toFloat()),
                            strokeWidth = 2f
                        )
                    }
                }

                "p8" -> {
                    // ---- Asymmetrical Ochre Satin Drape (Christie Brown, Ghana) ----
                    // Ochre-rust satin drape with curved vectors and gold threads
                    val ochreBrush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFD49E35), Color(0xFF8E6316))
                    )
                    drawRect(brush = ochreBrush, size = size)

                    // Drawing liquid satin wave sheets using Bezier curves and fill
                    val wavePath1 = Path().apply {
                        moveTo(0f, height * 0.2f)
                        quadraticTo(width * 0.5f, height * 0.5f, width, height * 0.1f)
                        lineTo(width, height)
                        lineTo(0f, height)
                        close()
                    }
                    drawPath(path = wavePath1, color = Color(0xFFAB781E).copy(alpha = 0.85f))

                    val wavePath2 = Path().apply {
                        moveTo(0f, height * 0.45f)
                        quadraticTo(width * 0.4f, height * 0.8f, width, height * 0.35f)
                        lineTo(width, height)
                        lineTo(0f, height)
                        close()
                    }
                    drawPath(path = wavePath2, color = Color(0xFF7A4E0B).copy(alpha = 0.9f))

                    // Delicate golden embroideries lines at top shoulders
                    drawCircle(
                        color = Color(0xFFFFD700),
                        radius = 48f,
                        center = Offset(width * 0.8f, height * 0.15f),
                        style = Stroke(width = 4f)
                    )
                    drawCircle(
                        color = Color(0xFFFFD700),
                        radius = 24f,
                        center = Offset(width * 0.8f, height * 0.15f),
                        style = Stroke(width = 2f)
                    )
                }

                "p9" -> {
                    // ---- Marrakech Sunset Cotton Gown (Sindiso Khumalo) ----
                    // Coral gradient from sunset red to orange candy
                    val sunsetBrush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFE2533F), Color(0xFFE88147))
                    )
                    drawRect(brush = sunsetBrush, size = size)

                    // Draw sun disk rising from bottom edge
                    drawCircle(
                        color = Color(0xFFFFCC33).copy(alpha = 0.4f),
                        radius = 120f,
                        center = Offset(width / 2, height * 0.85f)
                    )

                    // Pintucking tiered mini-strips at waist
                    drawRect(
                        color = Color(0xFFAC2C1C),
                        topLeft = Offset(0f, height * 0.5f),
                        size = Size(width, 24f)
                    )
                    drawRect(
                        color = Color(0xFFFFF0CA).copy(alpha = 0.4f),
                        topLeft = Offset(0f, height * 0.51f),
                        size = Size(width, 6f)
                    )

                    // Fine radial threads
                    for (angle in 0..180 step 15) {
                        val rad = Math.toRadians(angle.toDouble())
                        val endX = (width / 2) + Math.cos(rad).toFloat() * 180f
                        val endY = (height * 0.85f) - Math.sin(rad).toFloat() * 180f
                        drawLine(
                            color = Color.White.copy(alpha = 0.25f),
                            start = Offset(width / 2, height * 0.85f),
                            end = Offset(endX, endY),
                            strokeWidth = 3f
                        )
                    }
                }

                else -> {
                    // Default fallback: Elegant terracotta radial background
                    val defaultBrush = Brush.radialGradient(
                        colors = listOf(Color(0xFFC1502E), Color(0xFF1E1B18)),
                        radius = width * 0.7f
                    )
                    drawRect(brush = defaultBrush, size = size)
                }
            }
        }
    }
}

@Composable
fun CuratedProductGrid(
    products: List<Product>,
    designers: List<com.example.data.model.Designer>,
    favoriteIds: Set<String>,
    formatPrice: (Double) -> String,
    onFavoriteClick: (String) -> Unit,
    onProductClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    showPlaceholdersIfEmpty: Boolean = true
) {
    if (products.isEmpty() && showPlaceholdersIfEmpty) {
        // Render 4 beautiful skeleton placeholder cards side by side in a grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = modifier.testTag("placeholder_product_grid")
        ) {
            items(4) { index ->
                ProductPlaceholderCard(index = index)
            }
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = modifier.testTag("curated_product_grid")
        ) {
            items(products, key = { it.id }) { product ->
                val isFav = favoriteIds.contains(product.id)
                val designer = designers.find { it.id == product.designerId }
                FashionProductCard(
                    product = product,
                    isFavorite = isFav,
                    designer = designer,
                    formatPrice = formatPrice,
                    onFavoriteClick = { onFavoriteClick(product.id) },
                    onProductClick = { onProductClick(product.id) }
                )
            }
        }
    }
}

@Composable
fun ProductPlaceholderCard(
    index: Int,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val alphaAnim by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shimmer_alpha"
    )

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("placeholder_card_$index")
    ) {
        Column {
            // Placeholder Image Frame
            Box(
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = alphaAnim),
                        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Curved aesthetic lines running through placeholder to emulate apparel pattern drafting
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    // Smooth diagonal line to indicate empty frame
                    drawLine(
                        color = Color.Gray.copy(alpha = 0.15f),
                        start = Offset(0f, h * 0.3f),
                        end = Offset(w, h * 0.7f),
                        strokeWidth = 4f
                    )
                    drawCircle(
                        color = Color.Gray.copy(alpha = 0.1f),
                        radius = 40f,
                        center = Offset(w / 2, h / 2)
                    )
                }
                
                Text(
                    text = "LUMIVAH PIECE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                )
            }

            // Dummy Description / Info Content
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Designer Name Placeholder Box
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(10.dp)
                            .background(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = alphaAnim),
                                shape = RoundedCornerShape(5.dp)
                            )
                    )

                    // Rating Placeholder Box
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f),
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(8.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(4.dp)
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Product Name Placeholder Box
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .height(14.dp)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = alphaAnim * 0.5f),
                            shape = RoundedCornerShape(7.dp)
                        )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Price Placeholder Box
                Box(
                    modifier = Modifier
                        .width(60.dp)
                        .height(18.dp)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = alphaAnim * 0.7f),
                            shape = RoundedCornerShape(9.dp)
                        )
                )
            }
        }
    }
}

@Composable
fun FashionProductCard(
    product: Product,
    isFavorite: Boolean,
    designer: com.example.data.model.Designer?,
    formatPrice: (Double) -> String,
    onFavoriteClick: () -> Unit,
    onProductClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isHovered by remember { mutableStateOf(false) }
    var isTapRevealed by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        if (event.type == PointerEventType.Enter) {
                            isHovered = true
                        } else if (event.type == PointerEventType.Exit) {
                            isHovered = false
                        }
                    }
                }
            }
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onProductClick)
                .testTag("product_card_${product.id}")
        ) {
            Column {
                // Stylized Fashion Graphic Canvas Frame
                Box(
                    modifier = Modifier
                        .height(200.dp)
                        .fillMaxWidth()
                ) {
                    FashionItemPhoto(
                        product = product,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Favorite round button with 48dp target check (Sophisticated translucent dark)
                    IconButton(
                        onClick = onFavoriteClick,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .size(40.dp)
                            .background(Color.Black.copy(alpha = 0.65f), RoundedCornerShape(20.dp))
                            .testTag("fav_btn_${product.id}")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite Toggle",
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.85f),
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    // Fabric Tag Overlay
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(8.dp)
                            .background(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = product.fabrics.firstOrNull() ?: "Linen",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Small "ⓘ Bio" badge overlay on top left (as tactile trigger for touch screen users)
                    IconButton(
                        onClick = {
                            isTapRevealed = !isTapRevealed
                        },
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .size(40.dp)
                            .background(Color.Black.copy(alpha = 0.65f), RoundedCornerShape(20.dp))
                            .testTag("designer_bio_trigger_${product.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Designer Info",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Description text
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = product.designerName.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = "Rating",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = product.rating.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = formatPrice(product.priceUSD),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // Luxurious dark slide-up/fade overlay for biography
        AnimatedVisibility(
            visible = isHovered || isTapRevealed,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it / 4 }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 4 }),
            modifier = Modifier
                .matchParentSize()
                .clip(RoundedCornerShape(16.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.88f))
                    .padding(16.dp)
                    .testTag("designer_bio_overlay_${product.id}")
            ) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = product.designerName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = designer?.let { "${it.city}, ${it.country}" } ?: "Handcrafted",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = designer?.bio ?: "Hand-selected African luxury designer focusing on sustainable materials, drapes, and cultural heritage preservation.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = onProductClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("View Piece", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}

@Composable
fun ProductExpandedInfoModal(
    product: Product,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(24.dp),
            modifier = modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.85f)
                .testTag("product_expanded_info_modal")
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header Image Frame & Close Button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                ) {
                    FashionItemPhoto(
                        product = product,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Close round button (top-right)
                    IconButton(
                        onClick = onDismissRequest,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                            .size(36.dp)
                            .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(18.dp))
                            .testTag("modal_close_button")
                    ) {
                        Text(
                            text = "✕",
                            color = Color.White,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Luxury Branding Banner Overlaid on Photo
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f))
                                )
                            )
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Column {
                            Text(
                                text = product.designerName.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = product.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Scrollable details section
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(18.dp)
                ) {
                    // Section 1: Narrative & Description
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("✨", fontSize = 16.sp)
                        Text(
                            text = "LUMIVAH COUTURE NARRATIVE",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = product.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Section 2: Heritage Fabric Materials
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("🪡", fontSize = 16.sp)
                        Text(
                            text = "FABRIC HERITAGE & MATERIALS",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Display fabrics tags
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                    ) {
                        product.fabrics.forEach { fabric ->
                            Box(
                                modifier = Modifier
                                    .background(
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                        RoundedCornerShape(8.dp)
                                    )
                                    .border(
                                        1.dp,
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                                        RoundedCornerShape(8.dp)
                                    )
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = fabric,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Dynamic description of fabric heritage
                    val heritageText = when {
                        product.fabrics.any { it.contains("Linen", ignoreCase = true) } -> {
                            "Handloomed luxury linen sourced sustainably from artisanal cooperatives in West Africa. Known for its airy breatheability, exceptional strength, and authentic organic slub texture."
                        }
                        product.fabrics.any { it.contains("Adire", ignoreCase = true) } -> {
                            "Authentic Yoruba Adire hand-dyed cotton using traditional resist-dyeing methods in Abeokuta, Nigeria. Each pattern tells a historic story of wealth, wisdom, and life's journey."
                        }
                        product.fabrics.any { it.contains("Kente", ignoreCase = true) } -> {
                            "Prestige strip-woven handloom cotton silk representing ancient Ashanti royalty. Features rich complex geometric representations of moral philosophies and spiritual heritage."
                        }
                        product.fabrics.any { it.contains("Silk", ignoreCase = true) } -> {
                            "Sublime mulberry silk blend curated with gold filigree highlights. Masterfully draped to shimmer elegantly under golden hour light, honoring ancient royal silhouettes."
                        }
                        else -> {
                            "Premium handcrafted textile selected for its cultural preservation, rich heritage weave, sustainable cotton sourcing, and beautiful skin-feel."
                        }
                    }
                    Text(
                        text = heritageText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Section 3: Premium Sizing Guide
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("📐", fontSize = 16.sp)
                        Text(
                            text = "SIZING GUIDE & COUTURE FITTING",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Because each piece is individually hand-sculpted, verify your frame using our canonical measurements. We cater to responsive custom sizes.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(bottom = 10.dp)
                    )

                    // Sizing guide table/cells
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f),
                                RoundedCornerShape(12.dp)
                            )
                            .clip(RoundedCornerShape(12.dp))
                    ) {
                        // Header row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
                                .padding(vertical = 8.dp, horizontal = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("SIZE", modifier = Modifier.weight(1.2f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text("BUST", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center)
                            Text("WAIST", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center)
                            Text("HIPS", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center)
                            Text("LENGTH", modifier = Modifier.weight(1.2f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center)
                        }

                        // Size row data helper
                        val sizeSpecs = listOf(
                            SizeSpecRow("S", "84-88 cm", "66-70 cm", "90-94 cm", "110 cm"),
                            SizeSpecRow("M", "88-92 cm", "70-74 cm", "94-98 cm", "112 cm"),
                            SizeSpecRow("L", "92-96 cm", "74-78 cm", "98-102 cm", "114 cm"),
                            SizeSpecRow("XL", "96-102 cm", "78-84 cm", "102-108 cm", "116 cm")
                        )

                        sizeSpecs.forEachIndexed { idx, spec ->
                            val isEven = idx % 2 == 0
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        if (isEven) MaterialTheme.colorScheme.surface
                                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                    )
                                    .padding(vertical = 10.dp, horizontal = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(spec.sizeName, modifier = Modifier.weight(1.2f), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                                Text(spec.bust, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
                                Text(spec.waist, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
                                Text(spec.hips, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
                                Text(spec.length, modifier = Modifier.weight(1.2f), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Garment care tips
                    Text(
                        text = "💡 PROFESSIONAL GARMENT CARE:\nDry clean recommended to preserve dye structure and premium gold embroidery details. Otherwise, cool hand wash gently with neutral soap. Medium iron with fabric shield.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        lineHeight = 16.sp,
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(10.dp)
                    )
                }

                // Bottom actions (Close)
                Button(
                    onClick = onDismissRequest,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(48.dp)
                        .testTag("modal_dismiss_confirm_btn")
                ) {
                    Text("DONE", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

data class SizeSpecRow(
    val sizeName: String,
    val bust: String,
    val waist: String,
    val hips: String,
    val length: String
)
