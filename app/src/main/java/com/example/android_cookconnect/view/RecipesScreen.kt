package com.example.android_cookconnect.view

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.android_cookconnect.view.ui.theme.brandSoft
import com.example.android_cookconnect.view.ui.theme.canvasBg
import com.example.android_cookconnect.view.ui.theme.cardBorder
import com.example.android_cookconnect.view.ui.theme.primaryColor
import com.example.android_cookconnect.view.ui.theme.primaryDark
import com.example.android_cookconnect.view.ui.theme.sageBg
import com.example.android_cookconnect.view.ui.theme.sageText
import com.example.android_cookconnect.view.ui.theme.textDark
import com.example.android_cookconnect.view.ui.theme.textMuted
import com.example.android_cookconnect.view.ui.theme.textSecondary

data class ExploreRecipeItem(
    val title: String,
    val description: String,
    val category: String,
    val rating: String,
    val meta: String,
    val ingredients: List<String>,
    val imageRes: Int
)

@Composable
fun RecipesScreenBody() {
    val context = LocalContext.current

    var searchQuery by remember { mutableStateOf("") }
    var activeIngredients by remember { mutableStateOf(listOf("garlic", "pasta")) }

    val allRecipes = listOf(
        ExploreRecipeItem(
            title = "Creamy Garlic Herb Pasta",
            description = "Silky garlic parmesan pasta tossed with fresh parsley, basil, and cracked black pepper.",
            category = "Dinner",
            rating = "4.8",
            meta = "25 mins  \u2022  Shared by Sarah Jenkins",
            ingredients = listOf("garlic", "pasta", "parmesan", "parsley", "basil"),
            imageRes = R.drawable.recipe_garlic_pasta
        ),
        ExploreRecipeItem(
            title = "Roasted Chickpea Salad",
            description = "Crispy spiced chickpeas over crisp greens, cherry tomatoes, and lemon dressing.",
            category = "Lunch",
            rating = "4.7",
            meta = "20 mins  \u2022  Shared by Priya Patel",
            ingredients = listOf("chickpeas", "greens", "tomatoes", "lemon", "garlic"),
            imageRes = R.drawable.recipe_chickpea_salad
        ),
        ExploreRecipeItem(
            title = "Berry Acai Bowl",
            description = "Chilled acai smoothie topped with sliced banana, fresh blueberries, chia seeds, and granola.",
            category = "Breakfast",
            rating = "4.9",
            meta = "10 mins  \u2022  Shared by Maya Lin",
            ingredients = listOf("acai", "banana", "blueberries", "granola"),
            imageRes = R.drawable.recipe_acai_bowl
        ),
        ExploreRecipeItem(
            title = "One-Pan Herb Garlic Spaghetti",
            description = "Quick weeknight spaghetti infused with toasted garlic, olive oil, chili flakes, and fresh herbs.",
            category = "Dinner",
            rating = "4.9",
            meta = "15 mins  \u2022  Shared by Manish Maharjan",
            ingredients = listOf("garlic", "pasta", "spaghetti", "olive oil", "herbs"),
            imageRes = R.drawable.recipe_herb_spaghetti
        ),
        ExploreRecipeItem(
            title = "Mini Fridge Veggie Fried Rice",
            description = "Savory leftover rice stir-fried with eggs, carrots, peas, scallions, and soy sauce.",
            category = "Lunch",
            rating = "4.9",
            meta = "18 mins  \u2022  Shared by Aarav Shrestha",
            ingredients = listOf("rice", "egg", "carrots", "peas", "soy sauce"),
            imageRes = R.drawable.recipe_fried_rice
        ),
        ExploreRecipeItem(
            title = "Air Fryer Custard French Toast",
            description = "Golden brioche slices crisped in the air fryer and topped with berries and maple syrup.",
            category = "Breakfast",
            rating = "4.8",
            meta = "10 mins  \u2022  Shared by Manish Maharjan",
            ingredients = listOf("bread", "egg", "milk", "berries", "syrup"),
            imageRes = R.drawable.recipe_french_toast
        )
    )

    val filteredRecipes = allRecipes.filter { recipe ->
        val query = searchQuery.trim().lowercase()
        if (query.isEmpty()) {
            true
        } else {
            recipe.title.lowercase().contains(query) ||
                recipe.description.lowercase().contains(query) ||
                recipe.category.lowercase().contains(query) ||
                recipe.ingredients.any { it.contains(query) }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = canvasBg),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Heading
        item {
            Column {
                Text(
                    text = "Explore Recipes",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = textDark
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Search by dish name or ingredients you have.",
                    fontSize = 13.sp,
                    fontFamily = FontFamily.Serif,
                    color = textSecondary
                )
            }
        }

        // Search Input
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "garlic, pasta",
                        fontFamily = FontFamily.Serif,
                        color = textMuted
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Search recipes",
                        tint = primaryColor
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = primaryColor,
                    unfocusedBorderColor = primaryColor
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Matched Ingredient Chips
        if (activeIngredients.isNotEmpty()) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Ingredients:",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = textMuted
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(activeIngredients) { ingredient ->
                            Text(
                                text = "$ingredient \u00D7",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = primaryDark,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(color = brandSoft)
                                    .clickable {
                                        activeIngredients = activeIngredients - ingredient
                                    }
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Empty State or Scrollable Recipe Cards
        if (filteredRecipes.isEmpty()) {
            item {
                Text(
                    text = "No recipes matched \"$searchQuery\".",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Serif,
                    color = textMuted,
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            }
        } else {
            items(filteredRecipes) { recipe ->
                val isSageBadge = recipe.category == "Lunch"

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            Toast.makeText(context, recipe.title, Toast.LENGTH_SHORT).show()
                        },
                    shape = RoundedCornerShape(18.dp),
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
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = recipe.category,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isSageBadge) sageText else primaryDark,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(if (isSageBadge) sageBg else brandSoft)
                                        .padding(horizontal = 9.dp, vertical = 3.dp)
                                )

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

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = recipe.title,
                                fontSize = 17.sp,
                                lineHeight = 22.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif,
                                color = textDark
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = recipe.description,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                fontFamily = FontFamily.Serif,
                                color = textSecondary
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = recipe.meta,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = textMuted
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipesScreenPreview() {
    RecipesScreenBody()
}
