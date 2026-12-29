package com.example.android_cookconnect.view

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android_cookconnect.R
import com.example.android_cookconnect.view.ui.theme.accentAmber
import com.example.android_cookconnect.view.ui.theme.canvasBg
import com.example.android_cookconnect.view.ui.theme.cardBorder
import com.example.android_cookconnect.view.ui.theme.inputBorder
import com.example.android_cookconnect.view.ui.theme.primaryColor
import com.example.android_cookconnect.view.ui.theme.primaryDark
import com.example.android_cookconnect.view.ui.theme.textDark
import com.example.android_cookconnect.view.ui.theme.textMuted
import com.example.android_cookconnect.view.ui.theme.textSecondary

data class SampleRecipeItem(
    val title: String,
    val subtitle: String,
    val rating: String,
    val category: String,
    val imageRes: Int
)

@Composable
fun HomeScreenBody(
    onSeeAllClick: () -> Unit = {},
    onSearchClick: () -> Unit = {}
) {
    val context = LocalContext.current

    val categories = listOf("All", "Breakfast", "Lunch", "Dinner", "Desserts")
    var selectedCategory by remember { mutableStateOf("All") }

    val featuredRecipes = listOf(
        SampleRecipeItem(
            title = "Creamy Garlic Pasta",
            subtitle = "25 mins \u2022 Dinner",
            rating = "4.8",
            category = "Dinner",
            imageRes = R.drawable.recipe_garlic_pasta
        ),
        SampleRecipeItem(
            title = "Berry Acai Bowl",
            subtitle = "10 mins \u2022 Breakfast",
            rating = "4.9",
            category = "Breakfast",
            imageRes = R.drawable.recipe_acai_bowl
        )
    )

    val quickPicks = listOf(
        SampleRecipeItem(
            title = "One-Pan Herb Garlic Spaghetti",
            subtitle = "15 mins \u2022 Easy Prep \u2022 \u2605 4.9",
            rating = "4.9",
            category = "Dinner",
            imageRes = R.drawable.recipe_herb_spaghetti
        ),
        SampleRecipeItem(
            title = "Mini Fridge Veggie Fried Rice",
            subtitle = "18 mins \u2022 Budget Savvy \u2022 \u2605 4.9",
            rating = "4.9",
            category = "Lunch",
            imageRes = R.drawable.recipe_fried_rice
        )
    )

    val visibleFeatured = if (selectedCategory == "All") {
        featuredRecipes
    } else {
        featuredRecipes.filter { it.category == selectedCategory }.ifEmpty { featuredRecipes }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = canvasBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Search Bar Trigger
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White)
                .border(1.dp, inputBorder, RoundedCornerShape(14.dp))
                .clickable { onSearchClick() }
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "Search",
                tint = textMuted,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "Search recipes or ingredients...",
                fontSize = 13.sp,
                fontFamily = FontFamily.Serif,
                color = textMuted
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Explore Categories
        Text(
            text = "Explore Categories",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = textDark
        )
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                val isSelected = category == selectedCategory
                Text(
                    text = category,
                    fontSize = 12.sp,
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
                        .padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Featured Recipes
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Featured Recipes",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = textDark
            )
            Text(
                text = "See all \u2192",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = primaryDark,
                modifier = Modifier.clickable { onSeeAllClick() }
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visibleFeatured) { recipe ->
                Card(
                    modifier = Modifier
                        .width(169.dp)
                        .clickable {
                            Toast.makeText(context, recipe.title, Toast.LENGTH_SHORT).show()
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, cardBorder)
                ) {
                    Column {
                        Image(
                            painter = painterResource(recipe.imageRes),
                            contentDescription = recipe.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(118.dp)
                        )
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = recipe.title,
                                fontSize = 14.sp,
                                lineHeight = 18.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif,
                                color = textDark
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = recipe.subtitle,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Serif,
                                color = textMuted
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(Color.White)
                                    .border(1.dp, cardBorder, RoundedCornerShape(50))
                                    .padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = "Rating",
                                    tint = accentAmber,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = recipe.rating,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = accentAmber
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Quick Student Picks
        Text(
            text = "Quick Student Picks",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = textDark
        )

        Spacer(modifier = Modifier.height(10.dp))

        quickPicks.forEach { recipe ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clickable {
                        Toast.makeText(context, recipe.title, Toast.LENGTH_SHORT).show()
                    },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, cardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(recipe.imageRes),
                        contentDescription = recipe.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(62.dp)
                            .clip(RoundedCornerShape(10.dp))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = recipe.title,
                            fontSize = 14.sp,
                            lineHeight = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Serif,
                            color = textDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = recipe.subtitle,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            color = textMuted
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreenBody()
}
