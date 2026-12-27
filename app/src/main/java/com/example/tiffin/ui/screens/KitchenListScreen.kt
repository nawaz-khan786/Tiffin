
package com.example.tiffin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tiffin.model.Kitchen

private val TiffinGreen = Color(0xFF176B45)
private val TiffinDarkGreen = Color(0xFF10452F)
private val TiffinBackground = Color(0xFFFAF9F5)
private val TiffinGold = Color(0xFFE5A93D)
private val TiffinText = Color(0xFF24352B)
private val TiffinMuted = Color(0xFF78847B)
private val TiffinBorder = Color(0xFFE9EDE7)

@Composable
fun KitchenListScreen(
    kitchens: List<Kitchen>,
    isLoading: Boolean,
    errorMessage: String?,
    onKitchenClick: (Int) -> Unit,
    onRetry: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredKitchens = remember(kitchens, searchQuery) {
        kitchens.filter { kitchen ->
            kitchen.name.contains(searchQuery, ignoreCase = true) ||
                    kitchen.cuisine.contains(searchQuery, ignoreCase = true) ||
                    kitchen.area.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TiffinBackground)
    ) {
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = TiffinGreen)
                }
            }

            errorMessage != null -> {
                EmptyMessage(
                    title = "Something went wrong",
                    message = errorMessage,
                    buttonText = "Try Again",
                    onButtonClick = onRetry
                )
            }

            kitchens.isEmpty() -> {
                EmptyMessage(
                    title = "No kitchens available",
                    message = "Please check again later.",
                    buttonText = "Refresh",
                    onButtonClick = onRetry
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {

                    // Premium welcome header - scrolls with the list
                    item {
                        WelcomeHeader()
                    }

                    // Search bar
                    item {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 18.dp,
                                    vertical = 20.dp
                                ),
                            placeholder = {
                                Text(
                                    "Search kitchen, cuisine or area",
                                    color = TiffinMuted,
                                    fontSize = 13.sp
                                )
                            },
                            leadingIcon = {
                                Text(
                                    text = "⌕",
                                    fontSize = 27.sp,
                                    color = TiffinGreen
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TiffinGreen,
                                unfocusedBorderColor = TiffinBorder,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                cursorColor = TiffinGreen
                            )
                        )
                    }

                    // Explore Kitchens heading
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    start = 18.dp,
                                    end = 18.dp,
                                    bottom = 16.dp
                                ),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Explore Kitchens",
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TiffinText
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Find your everyday favourite meal",
                                    fontSize = 12.sp,
                                    color = TiffinMuted
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFFE8F2EB)
                            ) {
                                Text(
                                    text = "${filteredKitchens.size} Kitchens",
                                    modifier = Modifier.padding(
                                        horizontal = 11.dp,
                                        vertical = 8.dp
                                    ),
                                    color = TiffinGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    if (filteredKitchens.isEmpty()) {
                        item {
                            EmptyMessage(
                                title = "No matching kitchens",
                                message = "Try another kitchen name or area.",
                                buttonText = "Clear Search",
                                onButtonClick = { searchQuery = "" }
                            )
                        }
                    } else {
                        items(
                            items = filteredKitchens,
                            key = { it.id }
                        ) { kitchen ->
                            KitchenItemCard(
                                kitchen = kitchen,
                                onClick = {
                                    onKitchenClick(kitchen.id)
                                },
                                modifier = Modifier.padding(
                                    horizontal = 18.dp,
                                    vertical = 7.dp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WelcomeHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF218052),
                        TiffinDarkGreen
                    )
                )
            )
            .padding(
                horizontal = 22.dp,
                vertical = 27.dp
            )
    ) {
        Column {
            // Brand label
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(9.dp),
                    color = Color.White.copy(alpha = 0.18f)
                ) {
                    Text(
                        text = "T",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        ),
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 17.sp
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "TIFFIN",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "FRESH • HOMEMADE",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Homemade Happiness,",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 33.sp
            )

            Text(
                text = "Delivered Fresh.",
                color = Color(0xFFFFD78A),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 33.sp
            )

            Spacer(modifier = Modifier.height(11.dp))

            Text(
                text = "Discover delicious home-style meals\nprepared with care, just for you.",
                color = Color.White.copy(alpha = 0.86f),
                fontSize = 13.sp,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(19.dp))

            Surface(
                shape = RoundedCornerShape(50.dp),
                color = Color.White.copy(alpha = 0.15f)
            ) {
                Row(
                    modifier = Modifier.padding(
                        horizontal = 13.dp,
                        vertical = 9.dp
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "✦",
                        color = Color(0xFFFFD78A),
                        fontSize = 13.sp
                    )

                    Spacer(modifier = Modifier.width(7.dp))

                    Text(
                        text = "Made fresh. Served with love.",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun KitchenItemCard(
    kitchen: Kitchen,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(17.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = kitchen.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TiffinText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = kitchen.cuisine,
                        fontSize = 12.sp,
                        color = TiffinMuted
                    )
                }

                Surface(
                    shape = RoundedCornerShape(9.dp),
                    color = Color(0xFFFFF5E4)
                ) {
                    Row(
                        modifier = Modifier.padding(
                            horizontal = 9.dp,
                            vertical = 7.dp
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "★",
                            color = TiffinGold,
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = kitchen.rating.toString(),
                            color = TiffinText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            HorizontalDivider(color = TiffinBorder)

            Spacer(modifier = Modifier.height(13.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⌖  ${kitchen.area}",
                    color = TiffinMuted,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )

                Surface(
                    shape = CircleShape,
                    color = if (kitchen.isVeg) {
                        Color(0xFFE9F5EB)
                    } else {
                        Color(0xFFFFEEEE)
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(
                            horizontal = 9.dp,
                            vertical = 6.dp
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .background(
                                    if (kitchen.isVeg) TiffinGreen
                                    else Color(0xFFD94B4B),
                                    CircleShape
                                )
                        )

                        Spacer(modifier = Modifier.width(5.dp))

                        Text(
                            text = if (kitchen.isVeg) "Veg" else "Non-Veg",
                            color = if (kitchen.isVeg) TiffinGreen
                            else Color(0xFFC04444),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFF3F7F2),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(
                        horizontal = 13.dp,
                        vertical = 11.dp
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Starting from",
                    color = TiffinMuted,
                    fontSize = 12.sp
                )

                Text(
                    text = "₹${kitchen.price} / tiffin",
                    color = TiffinGreen,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun EmptyMessage(
    title: String,
    message: String,
    buttonText: String,
    onButtonClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = TiffinText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = message,
            color = TiffinMuted,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onButtonClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = TiffinGreen
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(buttonText)
        }
    }
}
