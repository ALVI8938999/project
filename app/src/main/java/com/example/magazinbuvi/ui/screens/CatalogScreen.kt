package com.example.magazinbuvi.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import android.graphics.Color as AndroidColor
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.outlined.FilterAlt
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.magazinbuvi.domain.model.HomeBanner
import com.example.magazinbuvi.domain.model.Product
import com.example.magazinbuvi.ui.components.ProductIllustration
import com.example.magazinbuvi.ui.state.CatalogUiState

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    state: CatalogUiState,
    onSearchChange: (String) -> Unit,
    onToggleFeatured: (Boolean) -> Unit,
    onBrandSelected: (String?) -> Unit,
    onCategorySelected: (String?) -> Unit,
    onSubCategorySelected: (String?) -> Unit,
    onProductSelected: (Int) -> Unit,
    onAddToCart: (Product) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 170.dp),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item(span = { GridItemSpan(maxCurrentLineSpan) }) {
            CatalogHeader(
                query = state.filter.query,
                onSearchChange = onSearchChange
            )
        }

        if (state.banners.isNotEmpty()) {
            item(span = { GridItemSpan(maxCurrentLineSpan) }) {
                PromoBannerCarousel(banners = state.banners)
            }
        }

        item(span = { GridItemSpan(maxCurrentLineSpan) }) {
            BrandFilterRow(
                state = state,
                onBrandSelected = onBrandSelected
            )
        }

        if (state.categories.isNotEmpty()) {
            item(span = { GridItemSpan(maxCurrentLineSpan) }) {
                CategoryFilterRow(
                    categories = state.categories,
                    selected = state.filter.category,
                    onCategorySelected = onCategorySelected
                )
            }
        }

        if (state.subCategories.isNotEmpty()) {
            item(span = { GridItemSpan(maxCurrentLineSpan) }) {
                SubCategoryFilterRow(
                    subCategories = state.subCategories,
                    selected = state.filter.subCategory,
                    onSubCategorySelected = onSubCategorySelected
                )
            }
        }

        if (state.featured.isNotEmpty()) {
            item(span = { GridItemSpan(maxCurrentLineSpan) }) {
                FeaturedSection(state.featured, onProductSelected)
            }
        }

        item(span = { GridItemSpan(maxCurrentLineSpan) }) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Все товары",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                FilterChip(
                    selected = state.filter.onlyFeatured,
                    onClick = { onToggleFeatured(!state.filter.onlyFeatured) },
                    label = { Text("Только бестселлеры") }
                )
            }
        }

        if (state.products.isEmpty()) {
            item(span = { GridItemSpan(maxCurrentLineSpan) }) {
                Text(
                    text = "По выбранным фильтрам ничего не найдено",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(top = 48.dp)
                )
            }
        } else {
            items(state.products) { product ->
                ProductCard(
                    product = product,
                    onClick = { onProductSelected(product.id) },
                    onAddToCart = { onAddToCart(product) }
                )
            }
        }
    }
}

@Composable
private fun CatalogHeader(query: String, onSearchChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
                    )
                ),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {
        Text(
            text = "Каталог обуви",
            style = MaterialTheme.typography.headlineMedium.copy(
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = "Подберите пару для любого настроения",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
            ),
            modifier = Modifier.padding(top = 8.dp)
        )
        OutlinedTextField(
            value = query,
            onValueChange = onSearchChange,
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
            placeholder = { Text("Поиск по модели или бренду") },
            singleLine = true,
            shape = CircleShape,
            modifier = Modifier
                .padding(top = 18.dp)
                .fillMaxWidth()
        )
    }
}

@Composable
private fun PromoBannerCarousel(banners: List<HomeBanner>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(banners) { banner ->
            PromoBannerCard(banner)
        }
    }
}

@Composable
private fun PromoBannerCard(banner: HomeBanner) {
    val colorScheme = MaterialTheme.colorScheme
    Card(
        modifier = Modifier
            .width(300.dp)
            .height(180.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceVariant.copy(alpha = 0.7f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            ProductIllustration(
                imageName = banner.imageUrl,
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(28.dp))
            )
            val gradientColors = remember(banner.background, colorScheme) {
                runCatching {
                    val start = Color(AndroidColor.parseColor(banner.background)).copy(alpha = 0.85f)
                    val end = Color(AndroidColor.parseColor("#000000")).copy(alpha = 0.25f)
                    listOf(start, end)
                }.getOrElse {
                    listOf(
                        colorScheme.primary.copy(alpha = 0.85f),
                        colorScheme.primary.copy(alpha = 0.25f)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(28.dp))
                    .background(Brush.verticalGradient(colors = gradientColors))
            )
            Column(
                modifier = Modifier
                    .matchParentSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = banner.title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = colorScheme.onPrimary,
                            fontWeight = FontWeight.Black
                        )
                    )
                    Text(
                        text = banner.subtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = colorScheme.onPrimary.copy(alpha = 0.85f)
                        )
                    )
                }
                Text(
                    text = banner.cta,
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = colorScheme.onPrimary
                    )
                )
            }
        }
    }
}

@Composable
private fun BrandFilterRow(
    state: CatalogUiState,
    onBrandSelected: (String?) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Подбор по бренду",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = state.filter.brand == null,
                    onClick = { onBrandSelected(null) },
                    label = { Text("Все бренды") },
                    leadingIcon = { Icon(Icons.Outlined.FilterAlt, contentDescription = null) }
                )
            }
            items(state.brands) { brand ->
                FilterChip(
                    selected = state.filter.brand == brand,
                    onClick = {
                        onBrandSelected(if (state.filter.brand == brand) null else brand)
                    },
                    label = { Text(brand) }
                )
            }
        }
    }
}

@Composable
private fun CategoryFilterRow(
    categories: List<String>,
    selected: String?,
    onCategorySelected: (String?) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Категории",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                AssistChip(
                    onClick = { onCategorySelected(null) },
                    label = { Text("Все") },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (selected == null) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f) else Color.Transparent
                    )
                )
            }
            items(categories) { category ->
                val isSelected = selected == category
                AssistChip(
                    onClick = { onCategorySelected(if (isSelected) null else category) },
                    label = {
                        Text(
                            text = category,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f) else Color.Transparent
                    )
                )
            }
        }
    }
}

@Composable
private fun SubCategoryFilterRow(
    subCategories: List<String>,
    selected: String?,
    onSubCategorySelected: (String?) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Подкатегории",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                AssistChip(
                    onClick = { onSubCategorySelected(null) },
                    label = { Text("Все") },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (selected == null) MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f) else Color.Transparent
                    )
                )
            }
            items(subCategories) { subCategory ->
                val isSelected = selected == subCategory
                AssistChip(
                    onClick = { onSubCategorySelected(if (isSelected) null else subCategory) },
                    label = {
                        Text(
                            text = subCategory,
                            color = if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f) else Color.Transparent
                    )
                )
            }
        }
    }
}

@Composable
private fun FeaturedSection(
    featured: List<Product>,
    onProductSelected: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Избранные модели",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(featured) { product ->
                FeaturedProductCard(product = product, onClick = { onProductSelected(product.id) })
            }
        }
    }
}

@Composable
private fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    onAddToCart: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 260.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box {
                ProductIllustration(
                    imageName = product.imageUrl,
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                )
                Text(
                    text = product.brand,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelLarge.copy(color = MaterialTheme.colorScheme.primary)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "${product.category} • ${product.subCategory}",
                    style = MaterialTheme.typography.labelMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "от ${product.price.toInt()} ₽",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onClick) {
                    Text("Подробнее")
                }
                IconButton(onClick = onAddToCart) {
                    Icon(imageVector = Icons.Filled.AddShoppingCart, contentDescription = null)
                }
            }
        }
    }
}

@Composable
private fun FeaturedProductCard(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .height(210.dp)
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ProductIllustration(
                imageName = product.imageUrl,
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
            )
            Text(
                text = product.brand,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                text = "${product.category} • ${product.subCategory}",
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f))
            )
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "от ${product.price.toInt()} ₽",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black)
                )
                TextButton(onClick = onClick) {
                    Text("Смотреть")
                }
            }
        }
    }
}
