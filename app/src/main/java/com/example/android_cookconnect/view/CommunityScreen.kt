package com.example.android_cookconnect.view

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.android_cookconnect.view.ui.theme.brandSoft
import com.example.android_cookconnect.view.ui.theme.canvasBg
import com.example.android_cookconnect.view.ui.theme.cardBorder
import com.example.android_cookconnect.view.ui.theme.primaryColor
import com.example.android_cookconnect.view.ui.theme.primaryDark
import com.example.android_cookconnect.view.ui.theme.sageBg
import com.example.android_cookconnect.view.ui.theme.sageText
import com.example.android_cookconnect.view.ui.theme.surfaceSubtle
import com.example.android_cookconnect.view.ui.theme.textDark
import com.example.android_cookconnect.view.ui.theme.textMuted
import com.example.android_cookconnect.view.ui.theme.textSecondary

data class CommunityPostItem(
    val authorInitial: String,
    val authorName: String,
    val timeAgo: String,
    val type: String, // "Q&A" or "Experiences"
    val badgeText: String,
    val title: String,
    val body: String,
    val stats: String,
    val actionLabel: String,
    val imageRes: Int? = null
)

@Composable
fun CommunityScreenBody() {
    val context = LocalContext.current

    val tabs = listOf("All Posts", "Q&A", "Experiences")
    var selectedTab by remember { mutableStateOf("All Posts") }

    val posts = listOf(
        CommunityPostItem(
            authorInitial = "P",
            authorName = "Priya Patel",
            timeAgo = "2 hours ago",
            type = "Q&A",
            badgeText = "Kitchen Q&A",
            title = "Best budget swap for heavy cream in pasta?",
            body = "Trying to make creamy garlic pasta tonight with dorm staples\u2014does evaporated milk or Greek yogurt curdle less?",
            stats = "18 likes   \u2022   6 replies",
            actionLabel = "Answered \u2713"
        ),
        CommunityPostItem(
            authorInitial = "A",
            authorName = "Aarav Shrestha",
            timeAgo = "5 hours ago",
            type = "Experiences",
            badgeText = "Experience",
            title = "Made the One-Pan Garlic Pasta in 15 mins!",
            body = "Added roasted chili flakes and extra lemon zest\u2014super comforting after late lab hours.",
            stats = "34 likes   \u2022   11 replies",
            actionLabel = "View Thread \u2192",
            imageRes = R.drawable.recipe_garlic_pasta
        ),
        CommunityPostItem(
            authorInitial = "S",
            authorName = "Sarah Jenkins",
            timeAgo = "1 day ago",
            type = "Q&A",
            badgeText = "Kitchen Q&A",
            title = "How do you keep fried rice from getting mushy?",
            body = "Whenever I cook fried rice with fresh rice it sticks to the pan. Any quick tricks besides chilling overnight?",
            stats = "22 likes   \u2022   9 replies",
            actionLabel = "Answered \u2713"
        )
    )

    val visiblePosts = if (selectedTab == "All Posts") {
        posts
    } else {
        posts.filter { it.type == selectedTab }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = canvasBg),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Community",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        color = textDark
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Tips, Q&A, and real kitchen stories",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif,
                        color = textSecondary
                    )
                }

                Text(
                    text = "+ Post",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(color = primaryColor)
                        .clickable {
                            Toast.makeText(context, "Create post coming soon", Toast.LENGTH_SHORT).show()
                        }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }

        // Segmented Tabs
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(color = surfaceSubtle)
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                tabs.forEach { tab ->
                    val isSelected = tab == selectedTab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) Color.White else Color.Transparent)
                            .clickable { selectedTab = tab }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) primaryDark else textSecondary
                        )
                    }
                }
            }
        }

        // Scrollable Posts
        items(visiblePosts) { post ->
            val isQA = post.type == "Q&A"

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        Toast.makeText(context, "Opening ${post.title}", Toast.LENGTH_SHORT).show()
                    },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, cardBorder)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(color = if (isQA) sageText else primaryColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = post.authorInitial,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = post.authorName,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textDark
                                )
                                Text(
                                    text = post.timeAgo,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = textMuted
                                )
                            }
                        }

                        Text(
                            text = post.badgeText,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isQA) sageText else primaryDark,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(color = if (isQA) sageBg else brandSoft)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (post.imageRes != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(post.imageRes),
                                contentDescription = post.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(78.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = post.title,
                                    fontSize = 15.sp,
                                    lineHeight = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    fontFamily = FontFamily.Serif,
                                    color = textDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = post.body,
                                    fontSize = 12.sp,
                                    lineHeight = 17.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = textSecondary
                                )
                            }
                        }
                    } else {
                        Text(
                            text = post.title,
                            fontSize = 16.sp,
                            lineHeight = 21.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Serif,
                            color = textDark
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = post.body,
                            fontSize = 12.sp,
                            lineHeight = 18.sp,
                            fontFamily = FontFamily.Serif,
                            color = textSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = post.stats,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = textMuted
                        )
                        Text(
                            text = post.actionLabel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isQA) sageText else primaryDark
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommunityScreenPreview() {
    CommunityScreenBody()
}
