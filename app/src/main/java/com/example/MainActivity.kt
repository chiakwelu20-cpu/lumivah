package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.FashionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppContainer()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContainer() {
    val viewModel: FashionViewModel = viewModel()
    
    // Custom robust state-based navigation mapping the 5 primary luxury tabs
    var currentTab by remember { mutableStateOf("shop") }
    
    // Drilldown details states (Product detail and Designer detail)
    var selectedProductId by remember { mutableStateOf<String?>(null) }
    var selectedDesignerId by remember { mutableStateOf<String?>(null) }

    val cartItems by viewModel.cartItems.collectAsState()
    val cartCount = cartItems.sumOf { it.quantity }

    // Sophisticated Back button handling for sub-navigation screens
    BackHandler(enabled = selectedProductId != null || selectedDesignerId != null) {
        if (selectedProductId != null) {
            selectedProductId = null
        } else if (selectedDesignerId != null) {
            selectedDesignerId = null
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            // Display standard Material 3 bottom navigation bar only when not on product detail screen
            if (selectedProductId == null) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 6.dp,
                    windowInsets = WindowInsets.navigationBars,
                    modifier = Modifier.testTag("app_bottom_nav_bar")
                ) {
                    // Navigation Item: Shop Grid
                    NavigationBarItem(
                        selected = currentTab == "shop",
                        onClick = {
                            currentTab = "shop"
                            selectedDesignerId = null
                        },
                        icon = { Icon(Icons.Default.ShoppingBag, contentDescription = "Shop Tab") },
                        label = { Text("Shop") },
                        modifier = Modifier.testTag("nav_tab_shop")
                    )

                    // Navigation Item: Meet Designers
                    NavigationBarItem(
                        selected = currentTab == "designers",
                        onClick = {
                            currentTab = "designers"
                            selectedDesignerId = null
                        },
                        icon = { Icon(Icons.Default.Brush, contentDescription = "Designers Tab") },
                        label = { Text("Legends") },
                        modifier = Modifier.testTag("nav_tab_designers")
                    )

                    // Navigation Item: AI fashion stylist
                    NavigationBarItem(
                        selected = currentTab == "ai_stylist",
                        onClick = {
                            currentTab = "ai_stylist"
                            selectedDesignerId = null
                        },
                        icon = { Icon(Icons.Default.AutoAwesome, contentDescription = "AI Stylist Tab") },
                        label = { Text("AI Stylist") },
                        modifier = Modifier.testTag("nav_tab_ai_stylist")
                    )

                    // Navigation Item: Wishlists
                    NavigationBarItem(
                        selected = currentTab == "wishlist",
                        onClick = {
                            currentTab = "wishlist"
                            selectedDesignerId = null
                        },
                        icon = { Icon(Icons.Default.Favorite, contentDescription = "Wishlist Tab") },
                        label = { Text("Wishlist") },
                        modifier = Modifier.testTag("nav_tab_wishlist")
                    )

                    // Navigation Item: Shopping bag (Cart count dynamic indicator badge)
                    NavigationBarItem(
                        selected = currentTab == "cart",
                        onClick = {
                            currentTab = "cart"
                            selectedDesignerId = null
                        },
                        icon = {
                            BadgedBox(
                                badge = {
                                    if (cartCount > 0) {
                                        Badge {
                                            Text(
                                                text = cartCount.toString(),
                                                modifier = Modifier.testTag("cart_badge_label")
                                            )
                                        }
                                    }
                                }
                            ) {
                                Icon(Icons.Default.ShoppingCart, contentDescription = "Shopping bag count")
                            }
                        },
                        label = { Text("Bag") },
                        modifier = Modifier.testTag("nav_tab_cart")
                    )
                }
            }
        }
    ) { innerPadding ->
        
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (selectedProductId == null) innerPadding else PaddingValues(0.dp))
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Resolve active route screen
            if (selectedProductId != null) {
                ProductDetailScreen(
                    productId = selectedProductId!!,
                    viewModel = viewModel,
                    onBackClick = { selectedProductId = null },
                    onDesignerClick = { dId ->
                        selectedProductId = null
                        currentTab = "designers"
                        selectedDesignerId = dId
                    }
                )
            } else {
                when (currentTab) {
                    "shop" -> {
                        StorefrontScreen(
                            viewModel = viewModel,
                            onProductClick = { pId -> selectedProductId = pId }
                        )
                    }
                    "designers" -> {
                        DesignersScreen(
                            selectedDesignerId = selectedDesignerId,
                            viewModel = viewModel,
                            onDesignerSelect = { selectedDesignerId = it },
                            onProductClick = { pId -> selectedProductId = pId }
                        )
                    }
                    "ai_stylist" -> {
                        LumiStylistScreen(
                            viewModel = viewModel
                        )
                    }
                    "wishlist" -> {
                        FavoritesScreen(
                            viewModel = viewModel,
                            onProductClick = { pId -> selectedProductId = pId }
                        )
                    }
                    "cart" -> {
                        CartAndCheckoutScreen(
                            viewModel = viewModel,
                            onBackToStoreClick = { currentTab = "shop" }
                        )
                    }
                    else -> {
                        StorefrontScreen(
                            viewModel = viewModel,
                            onProductClick = { pId -> selectedProductId = pId }
                        )
                    }
                }
            }
        }
    }
}
