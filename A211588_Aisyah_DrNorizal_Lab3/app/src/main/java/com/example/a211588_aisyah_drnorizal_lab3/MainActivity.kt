package com.example.a211588_aisyah_drnorizal_lab3

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211588_aisyah_drnorizal_lab3.ui.theme.A211588_Aisyah_DrNorizal_Lab3Theme

// NOTE: No hardcoded colours here anymore.
// Every colour comes from MaterialTheme.colorScheme (Color.kt + Theme.kt),
// every text style from MaterialTheme.typography (Type.kt),
// and every corner from MaterialTheme.shapes (Shape.kt).

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Custom theme wraps the whole app, so every component inherits it
            A211588_Aisyah_DrNorizal_Lab3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SmartBillHome()
                }
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun SmartBillHome() {
    var billInput by remember { mutableStateOf("") }
    var billAmount by remember { mutableStateOf("156.40") }
    var billMessage by remember { mutableStateOf("") }
    var isBillExpanded by remember { mutableStateOf(false) }

    // Shortcuts to the theme
    val colors = MaterialTheme.colorScheme
    val type = MaterialTheme.typography
    val shapes = MaterialTheme.shapes

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // ---------- Header ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(shapes.small)
                        .background(colors.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "⚡", fontSize = 25.sp)
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                ) {
                    Text(
                        text = "SmartBill",
                        style = type.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = colors.primary
                    )
                    Text(
                        text = "Smarter Energy, Brighter Future",
                        style = type.labelSmall,
                        color = colors.onSurfaceVariant
                    )
                }

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(colors.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👤", fontSize = 23.sp)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ---------- Greeting Card (Task 2) ----------
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = colors.primaryContainer,
                    contentColor = colors.onPrimaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Good Morning,",
                            style = type.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Aisyah!",
                            style = type.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Manage your bills, track your usage and save energy.",
                            style = type.bodySmall
                        )
                    }
                    Text(text = "🌱", fontSize = 35.sp)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Matric No: A211588",
                style = type.bodySmall,
                color = colors.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(15.dp))

            // ---------- Electricity Bill Card (Task 2 + Task 3) ----------
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(),
                shape = shapes.extraLarge,
                colors = CardDefaults.cardColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    // Tap the header to expand / collapse
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isBillExpanded = !isBillExpanded },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "⚡", fontSize = 28.sp)
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 12.dp)
                        ) {
                            Text(
                                text = "Electricity Bill",
                                style = type.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isBillExpanded) "Tap to hide details"
                                else "Current Month · tap for details",
                                style = type.bodySmall,
                                color = colors.onPrimary.copy(alpha = 0.8f)
                            )
                        }
                        Text(
                            text = if (isBillExpanded) "⌄" else "›",
                            fontSize = 30.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = "RM $billAmount",
                        style = type.displaySmall,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(colors.secondaryContainer)
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "◷  Due in 5 days",
                            style = type.labelLarge,
                            color = colors.onSecondaryContainer
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Keep track of your electricity expenses.",
                        style = type.bodySmall,
                        color = colors.onPrimary.copy(alpha = 0.8f)
                    )

                    if (isBillExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = colors.onPrimary.copy(alpha = 0.3f))
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Billing Details",
                            style = type.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Billing Period: October 2026", style = type.bodyMedium)
                        Text(text = "Payment Status: Unpaid", style = type.bodyMedium)
                        Text(text = "Due Date: In 5 days", style = type.bodyMedium)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Update Electricity Bill",
                        style = type.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = colors.inversePrimary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = billInput,
                        onValueChange = { billInput = it },
                        label = { Text("Enter bill amount (RM)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = shapes.medium,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = colors.onPrimary,
                            unfocusedTextColor = colors.onPrimary,
                            focusedLabelColor = colors.onPrimary,
                            unfocusedLabelColor = colors.onPrimary.copy(alpha = 0.8f),
                            focusedBorderColor = colors.onPrimary,
                            unfocusedBorderColor = colors.onPrimary.copy(alpha = 0.6f),
                            cursorColor = colors.onPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            val amount = billInput.toDoubleOrNull()
                            if (amount != null && amount >= 0) {
                                billAmount = String.format("%.2f", amount)
                                billMessage = "Your bill has been updated successfully!"
                                billInput = ""
                            } else {
                                billMessage = "Please enter a valid amount."
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.onPrimary,
                            contentColor = colors.primary
                        )
                    ) {
                        Text("Update Bill", style = type.labelLarge)
                    }

                    if (billMessage.isNotEmpty()) {
                        Text(
                            text = billMessage,
                            style = type.bodySmall,
                            color = colors.inversePrimary,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            // ---------- Quick Actions ----------
            Text(
                text = "Quick Actions",
                style = type.titleLarge,
                fontWeight = FontWeight.Bold,
                color = colors.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ActionCard(
                    emoji = "🧾",
                    title = "Add Bill",
                    containerColor = colors.primaryContainer,
                    modifier = Modifier.weight(1f)
                )
                ActionCard(
                    emoji = "📊",
                    title = "View History",
                    containerColor = colors.secondaryContainer,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ActionCard(
                    emoji = "🔔",
                    title = "Reminder",
                    containerColor = colors.tertiaryContainer,
                    modifier = Modifier.weight(1f)
                )
                ActionCard(
                    emoji = "🌿",
                    title = "Energy Tips",
                    containerColor = colors.surfaceVariant,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // ---------- Bottom navigation ----------
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationItem("⌂", "Home", true)
            NavigationItem("▤", "Bills", false)
            NavigationItem("▥", "Analytics", false)
            NavigationItem("⚙", "Settings", false)
        }
    }
}

@Composable
fun ActionCard(
    emoji: String,
    title: String,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .animateContentSize()
            .clickable { isExpanded = !isExpanded },
        shape = MaterialTheme.shapes.large,
        // contentColor is picked automatically to match containerColor
        // (e.g. primaryContainer -> onPrimaryContainer)
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = emoji, fontSize = 30.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )

            if (isExpanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (title) {
                        "Add Bill" -> "Update your electricity bill amount."
                        "View History" -> "Check your previous electricity bills."
                        "Reminder" -> "Remember to pay your bill before the due date."
                        "Energy Tips" -> "Save electricity by switching off unused appliances."
                        else -> "Explore SmartBill features."
                    },
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun NavigationItem(
    emoji: String,
    title: String,
    selected: Boolean
) {
    val color = if (selected) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.onSurfaceVariant

    Column(
        modifier = Modifier.padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = emoji, fontSize = 22.sp, color = color)
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = color
        )
    }
}

@Preview(name = "Light", showBackground = true, showSystemUi = true)
@Composable
fun SmartBillHomePreview() {
    A211588_Aisyah_DrNorizal_Lab3Theme(darkTheme = false) {
        SmartBillHome()
    }
}

@Preview(name = "Dark", showBackground = true, showSystemUi = true)
@Composable
fun SmartBillHomeDarkPreview() {
    A211588_Aisyah_DrNorizal_Lab3Theme(darkTheme = true) {
        SmartBillHome()
    }
}
