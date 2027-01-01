package com.example.android_cookconnect.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android_cookconnect.view.ui.theme.brandSoft
import com.example.android_cookconnect.view.ui.theme.canvasBg
import com.example.android_cookconnect.view.ui.theme.cardBorder
import com.example.android_cookconnect.view.ui.theme.inputBorder
import com.example.android_cookconnect.view.ui.theme.primaryColor
import com.example.android_cookconnect.view.ui.theme.primaryDark
import com.example.android_cookconnect.view.ui.theme.textDark
import com.example.android_cookconnect.view.ui.theme.textMuted
import com.example.android_cookconnect.view.ui.theme.textSecondary

@Composable
fun ShareScreenBody() {
    val context = LocalContext.current

    val categories = listOf("Breakfast", "Lunch", "Dinner", "Snacks")

    var title by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Dinner") }
    var cookTime by remember { mutableStateOf("15 mins") }
    var servings by remember { mutableStateOf("2 servings") }
    var ingredients by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = canvasBg),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Share Recipe",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = textDark
                )
                Text(
                    text = "Draft",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryDark,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(color = brandSoft)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        // Photo Upload Dropzone
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .drawBehind {
                        drawRoundRect(
                            color = primaryColor,
                            cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx()),
                            style = Stroke(
                                width = 1.4.dp.toPx(),
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f), 0f)
                            )
                        )
                    }
                    .clickable {
                        Toast.makeText(context, "Photo picker coming soon", Toast.LENGTH_SHORT).show()
                    }
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(color = brandSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.PhotoCamera,
                        contentDescription = "Upload dish photo",
                        tint = primaryColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Upload Dish Photo",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryDark
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "JPG, PNG, or WebP up to 5 MB",
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Serif,
                    color = textMuted
                )
            }
        }

        // Recipe Title
        item {
            Column {
                Text(
                    text = "Recipe Title *",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textDark
                )
                Spacer(modifier = Modifier.height(5.dp))
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = {
                        Text(
                            text = "e.g., 15-Minute Garlic Butter Noodles",
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Serif,
                            color = textMuted
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = primaryColor,
                        unfocusedBorderColor = inputBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Category Chips
        item {
            Column {
                Text(
                    text = "Category *",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(categories) { category ->
                        val isSelected = category == selectedCategory
                        Text(
                            text = category,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isSelected) Color.White else textSecondary,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (isSelected) primaryColor else Color.White)
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) primaryColor else cardBorder,
                                    shape = RoundedCornerShape(50)
                                )
                                .clickable { selectedCategory = category }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Cook Time & Servings Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Cook Time *",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = textDark
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    OutlinedTextField(
                        value = cookTime,
                        onValueChange = { cookTime = it },
                        placeholder = {
                            Text(
                                text = "15 mins",
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Serif,
                                color = textMuted
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = primaryColor,
                            unfocusedBorderColor = inputBorder
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Servings",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = textDark
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    OutlinedTextField(
                        value = servings,
                        onValueChange = { servings = it },
                        placeholder = {
                            Text(
                                text = "2 servings",
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Serif,
                                color = textMuted
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = primaryColor,
                            unfocusedBorderColor = inputBorder
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Key Ingredients
        item {
            Column {
                Text(
                    text = "Key Ingredients (comma-separated)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textDark
                )
                Spacer(modifier = Modifier.height(5.dp))
                OutlinedTextField(
                    value = ingredients,
                    onValueChange = { ingredients = it },
                    placeholder = {
                        Text(
                            text = "garlic, noodles, butter, soy sauce, scallion",
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Serif,
                            color = textMuted
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = primaryColor,
                        unfocusedBorderColor = inputBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Short Description
        item {
            Column {
                Text(
                    text = "Short Description *",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textDark
                )
                Spacer(modifier = Modifier.height(5.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = {
                        Text(
                            text = "Describe flavor, quick steps, and serving tips...",
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Serif,
                            color = textMuted
                        )
                    },
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = primaryColor,
                        unfocusedBorderColor = inputBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Publish Recipe Button
        item {
            Button(
                onClick = {
                    if (title.isBlank() || cookTime.isBlank() || description.isBlank()) {
                        Toast.makeText(context, "Please fill in required fields", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Recipe ready to publish!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = primaryColor,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Publish Recipe",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShareScreenPreview() {
    ShareScreenBody()
}
