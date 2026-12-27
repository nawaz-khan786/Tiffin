
package com.example.tiffin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tiffin.model.Kitchen

private val DetailGreen = Color(0xFF176B45)
private val DetailDarkGreen = Color(0xFF10452F)
private val DetailBackground = Color(0xFFFAF9F5)
private val DetailGold = Color(0xFFE5A93D)
private val DetailText = Color(0xFF24352B)
private val DetailMuted = Color(0xFF78847B)
private val DetailBorder = Color(0xFFE9EDE7)

@Composable
fun KitchenDetailScreen(
    kitchen: Kitchen,
    isPaid: Boolean = false,
    onSubscribeClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailBackground)
    ) {

        // Scrollable kitchen information
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {

            // Kitchen hero header
            item {
                KitchenHeroHeader(kitchen = kitchen)
            }

            // Kitchen information chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 18.dp,
                            vertical = 18.dp
                        ),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InfoChip(
                        text = "★ ${kitchen.rating}",
                        background = Color(0xFFFFF4DF),
                        foreground = Color(0xFF9A691B),
                        modifier = Modifier.weight(1f)
                    )

                    InfoChip(
                        text = if (kitchen.isVeg) "Pure Veg" else "Non-Veg",
                        background = Color(0xFFE9F5EB),
                        foreground = DetailGreen,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // About section
            item {
                Column(
                    modifier = Modifier.padding(
                        horizontal = 18.dp
                    )
                ) {
                    SectionHeading(
                        title = "About this Kitchen",
                        subtitle = "A little more about your food"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 1.dp
                        )
                    ) {
                        Text(
                            text = kitchen.description,
                            modifier = Modifier.padding(17.dp),
                            color = DetailMuted,
                            fontSize = 14.sp,
                            lineHeight = 22.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    SectionHeading(
                        title = "Weekly Menu",
                        subtitle = "Fresh meals planned for every day"
                    )

                    Spacer(modifier = Modifier.height(13.dp))
                }
            }

            // Weekly menu cards
            items(kitchen.weeklyMenu) { menu ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 18.dp,
                            vertical = 5.dp
                        ),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 1.dp
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // Day indicator
                        Box(
                            modifier = Modifier
                                .size(43.dp)
                                .background(
                                    Color(0xFFE9F3EC),
                                    RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = menu.day.take(3).uppercase(),
                                color = DetailGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(13.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = menu.day,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = DetailText
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = menu.meal,
                                fontSize = 13.sp,
                                color = DetailMuted,
                                lineHeight = 19.sp
                            )
                        }

                        Text(
                            text = "✓",
                            color = DetailGreen,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Fixed bottom subscription bar
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 10.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        horizontal = 20.dp,
                        vertical = 14.dp
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {
                    Text(
                        text = "Starting from",
                        color = DetailMuted,
                        fontSize = 12.sp
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "₹${kitchen.price}",
                            color = DetailGreen,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.ExtraBold
                        )

                        Text(
                            text = " / tiffin",
                            color = DetailMuted,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(
                                bottom = 4.dp,
                                start = 3.dp
                            )
                        )
                    }
                }

                if (isPaid) {
                    Surface(
                        shape = RoundedCornerShape(13.dp),
                        color = Color(0xFFE8F4EB)
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = 16.dp,
                                vertical = 13.dp
                            ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "✓",
                                color = DetailGreen,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.width(7.dp))

                            Text(
                                text = "Subscribed",
                                color = DetailGreen,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                } else {
                    Button(
                        onClick = onSubscribeClick,
                        modifier = Modifier.height(49.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DetailGreen
                        ),
                        shape = RoundedCornerShape(13.dp),
                        contentPadding = PaddingValues(
                            horizontal = 24.dp
                        )
                    ) {
                        Text(
                            text = "Subscribe  →",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KitchenHeroHeader(kitchen: Kitchen) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF218052),
                        DetailDarkGreen
                    )
                )
            )
            .padding(
                horizontal = 22.dp,
                vertical = 30.dp
            )
    ) {
        Column {
            Text(
                text = "TIFFIN  /  KITCHEN DETAILS",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(23.dp))

            Text(
                text = kitchen.name,
                color = Color.White,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 34.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = kitchen.cuisine,
                color = Color(0xFFFFD78A),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(17.dp))

            Surface(
                shape = RoundedCornerShape(50.dp),
                color = Color.White.copy(alpha = 0.15f)
            ) {
                Text(
                    text = "⌖  ${kitchen.area}",
                    modifier = Modifier.padding(
                        horizontal = 13.dp,
                        vertical = 9.dp
                    ),
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun SectionHeading(
    title: String,
    subtitle: String
) {
    Column {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = DetailText
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = DetailMuted
        )
    }
}

@Composable
private fun InfoChip(
    text: String,
    background: Color,
    foreground: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = background
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(
                horizontal = 10.dp,
                vertical = 11.dp
            ),
            color = foreground,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
