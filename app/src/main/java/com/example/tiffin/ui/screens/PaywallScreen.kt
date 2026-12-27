
package com.example.tiffin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


private val PaywallGreen = Color(0xFF176B45)
private val PaywallDarkGreen = Color(0xFF10452F)
private val PaywallBackground = Color(0xFFFAF9F5)
private val PaywallGold = Color(0xFFFFD78A)
private val PaywallText = Color(0xFF24352B)
private val PaywallMuted = Color(0xFF78847B)

@Composable
fun PaywallScreen(
    onPurchaseClick: () -> Unit,
    purchaseTimeMillis: Long = 0L
) {
    // Calculate the estimated monthly plan activation time.
    val baseTime = if (purchaseTimeMillis > 0L) {
        purchaseTimeMillis
    } else {
        System.currentTimeMillis()
    }

    val activationTime = baseTime + (24 * 60 * 60 * 1000L)

    val dateFormat = SimpleDateFormat(
        "dd MMM yyyy, hh:mm a",
        Locale.US
    )

    val activationDate = dateFormat.format(Date(activationTime))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PaywallBackground)
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Premium hero section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF218052),
                            PaywallDarkGreen
                        )
                    )
                )
                .padding(
                    horizontal = 24.dp,
                    vertical = 32.dp
                )
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "TIFFIN",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = "🥗",
                    fontSize = 55.sp
                )

                Spacer(modifier = Modifier.height(17.dp))

                Text(
                    text = "Eat Fresh.\nEat Homemade.",
                    color = Color.White,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 36.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Enjoy the goodness of homemade meals,\nprepared with care every single day.",
                    color = Color.White.copy(alpha = 0.86f),
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(19.dp))

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color.White.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = "✦  YOUR HOMEMADE FOOD EXPERIENCE",
                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 9.dp
                        ),
                        color = PaywallGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }

        // Pricing section
        Column(
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Simple & Transparent Pricing",
                color = PaywallText,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(7.dp))

            Text(
                text = "Start today and explore homemade food.",
                color = PaywallMuted,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(22.dp))

            // First payment card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "STARTER OFFER",
                            color = PaywallGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.sp
                        )

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFE8F4EB)
                        ) {
                            Text(
                                text = "TODAY",
                                modifier = Modifier.padding(
                                    horizontal = 10.dp,
                                    vertical = 6.dp
                                ),
                                color = PaywallGreen,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "₹1",
                            color = PaywallGreen,
                            fontSize = 43.sp,
                            fontWeight = FontWeight.ExtraBold
                        )

                        Text(
                            text = "  first payment",
                            color = PaywallMuted,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(
                                bottom = 9.dp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Get started with just ₹1 today.",
                        color = PaywallMuted,
                        fontSize = 12.sp
                    )

                    Spacer(modifier = Modifier.height(17.dp))

                    HorizontalDivider(
                        color = Color(0xFFE9EDE7)
                    )

                    Spacer(modifier = Modifier.height(17.dp))

                    Text(
                        text = "NEXT MONTHLY PLAN",
                        color = PaywallMuted,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(7.dp))

                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "₹249",
                            color = PaywallText,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = " / month",
                            color = PaywallMuted,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(
                                bottom = 5.dp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(13.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(13.dp),
                        color = Color(0xFFF2F7F2)
                    ) {
                        Column(
                            modifier = Modifier.padding(13.dp)
                        ) {
                            Text(
                                text = "Monthly plan activation",
                                color = PaywallText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = activationDate,
                                color = PaywallGreen,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text(
                                text = "Scheduled 24 hours after the first payment.",
                                color = PaywallMuted,
                                fontSize = 11.sp,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(23.dp))

            // Benefits section
            Text(
                text = "Why choose Tiffin?",
                color = PaywallText,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(13.dp))

            BenefitItem(
                title = "Explore home kitchens",
                subtitle = "Discover different homemade food options."
            )

            BenefitItem(
                title = "View weekly menus",
                subtitle = "See the meals planned for each day."
            )

            BenefitItem(
                title = "Find your favourites",
                subtitle = "Browse kitchen details and meal pricing."
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Purchase button
            Button(
                onClick = onPurchaseClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PaywallGreen
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 3.dp
                )
            ) {
                Text(
                    text = "Continue with ₹1  →",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Demo purchase only. No real payment will be charged.",
                color = PaywallMuted,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "₹249/month plan is scheduled 24 hours after the first payment.",
                color = PaywallMuted,
                fontSize = 10.sp,
                lineHeight = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun BenefitItem(
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFE8F4EB)
        ) {
            Text(
                text = "✓",
                modifier = Modifier.padding(
                    horizontal = 11.dp,
                    vertical = 9.dp
                ),
                color = PaywallGreen,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                color = PaywallText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = subtitle,
                color = PaywallMuted,
                fontSize = 11.sp
            )
        }
    }
}
