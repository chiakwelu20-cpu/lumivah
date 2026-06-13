package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.api.GeminiClient
import com.example.data.db.AppDatabase
import com.example.data.db.CartEntity
import com.example.data.model.Designer
import com.example.data.model.Product
import com.example.data.repository.FashionRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FashionViewModel(application: Application) : AndroidViewModel(application) {

    enum class AppCurrency(
        val code: String,
        val symbol: String,
        val usdRate: Double,
        val displayName: String
    ) {
        USD("USD", "$", 1.0, "US Dollar (USD)"),
        NGN("NGN", "₦", 1500.0, "Naira (NGN)"),
        GHS("GHS", "GH₵", 15.0, "Cedi (GHS)"),
        ZAR("ZAR", "R", 19.0, "Rand (ZAR)"),
        KES("KES", "KSh", 130.0, "Shilling (KES)"),
        XOF("XOF", "CFA", 600.0, "CFA Franc (XOF)")
    }

    private val db = AppDatabase.getDatabase(application)
    private val repository = FashionRepository(db)

    // Currency Switcher State
    private val _selectedCurrency = MutableStateFlow(AppCurrency.USD)
    val selectedCurrency: StateFlow<AppCurrency> = _selectedCurrency.asStateFlow()

    fun selectCurrency(currency: AppCurrency) {
        _selectedCurrency.value = currency
    }

    fun formatPrice(priceUSD: Double, includeDecimals: Boolean = false): String {
        val currency = _selectedCurrency.value
        val converted = priceUSD * currency.usdRate
        return if (includeDecimals) {
            val formattedVal = String.format(java.util.Locale.US, "%,.2f", converted)
            "${currency.symbol}$formattedVal"
        } else {
            val formattedVal = String.format(java.util.Locale.US, "%,d", converted.toInt())
            "${currency.symbol}$formattedVal"
        }
    }

    enum class SortOption(val displayName: String) {
        DEFAULT("Default"),
        DESIGNER("Designer (A-Z)"),
        PRICE_LOW_HIGH("Price: Low to High"),
        PRICE_HIGH_LOW("Price: High to Low"),
        RATING("Rating (Highest)")
    }

    enum class PriceRange(val displayName: String, val min: Double?, val max: Double?) {
        ALL("All Prices", null, null),
        UNDER_300("Under $300", null, 300.0),
        BETWEEN_300_500("$300 - $500", 300.0, 500.0),
        OVER_500("Over $500", 500.0, null)
    }

    // UI filters
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _sortBy = MutableStateFlow(SortOption.DEFAULT)
    val sortBy: StateFlow<SortOption> = _sortBy.asStateFlow()

    private val _selectedDesignerId = MutableStateFlow<String?>("All")
    val selectedDesignerId: StateFlow<String?> = _selectedDesignerId.asStateFlow()

    private val _selectedPriceRange = MutableStateFlow(PriceRange.ALL)
    val selectedPriceRange: StateFlow<PriceRange> = _selectedPriceRange.asStateFlow()

    // Products & Designers
    val categories: List<String> = repository.getCategories()
    val designers: List<Designer> = repository.getDesigners()

    // Filtered Products Flow
    val productsFlow: StateFlow<List<Product>> = combine(
        _selectedCategory,
        _searchQuery,
        _sortBy,
        _selectedDesignerId,
        _selectedPriceRange
    ) { category, query, sort, designerId, priceRange ->
        var list = repository.getProducts()
        if (category != "All") {
            list = list.filter { it.category.equals(category, ignoreCase = true) }
        }
        if (query.isNotEmpty()) {
            list = list.filter {
                it.name.contains(query, ignoreCase = true) ||
                it.designerName.contains(query, ignoreCase = true) ||
                it.description.contains(query, ignoreCase = true)
            }
        }
        if (designerId != null && designerId != "All") {
            list = list.filter { it.designerId == designerId }
        }
        if (priceRange != PriceRange.ALL) {
            list = list.filter {
                val price = it.priceUSD
                val matchesMin = priceRange.min == null || price >= priceRange.min
                val matchesMax = priceRange.max == null || price <= priceRange.max
                matchesMin && matchesMax
            }
        }
        list = when (sort) {
            SortOption.DEFAULT -> list
            SortOption.DESIGNER -> list.sortedBy { it.designerName }
            SortOption.PRICE_LOW_HIGH -> list.sortedBy { it.priceUSD }
            SortOption.PRICE_HIGH_LOW -> list.sortedByDescending { it.priceUSD }
            SortOption.RATING -> list.sortedByDescending { it.rating }
        }
        list
    }.stateIn(viewModelScope, SharingStarted.Lazily, repository.getProducts())

    // Database Observables (Flows)
    val cartItems: StateFlow<List<CartEntity>> = repository.cartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteIds: StateFlow<Set<String>> = repository.favoriteItems
        .map { list -> list.map { it.productId }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    // Cart calculations
    val subtotalFlow: StateFlow<Double> = cartItems.map { items ->
        items.sumOf { it.priceUSD * it.quantity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    private val _shippingCountry = MutableStateFlow("United States")
    val shippingCountry: StateFlow<String> = _shippingCountry.asStateFlow()

    // DHL worldwide shipping rate mapping based on destination
    val shippingCostFlow: StateFlow<Double> = combine(cartItems, _shippingCountry) { items, country ->
        if (items.isEmpty()) return@combine 0.0
        // Standard high-end flat worldwide rates from African hubs via DHL Express
        when (country) {
            "Nigeria", "Ghana", "Senegal", "South Africa" -> 15.0 // Intra-Africa Shipping
            "United States", "Canada" -> 35.0                    // North America Express
            "United Kingdom", "France", "Germany" -> 28.0        // Europe Express
            else -> 45.0                                         // Rest of World Express
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val grandTotalFlow: StateFlow<Double> = combine(subtotalFlow, shippingCostFlow) { sub, ship ->
        sub + ship
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    // AI Stylist States
    private val _aiResponse = MutableStateFlow<String?>(null)
    val aiResponse: StateFlow<String?> = _aiResponse.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    // Active Checkout Process State
    private val _checkoutSuccess = MutableStateFlow(false)
    val checkoutSuccess: StateFlow<Boolean> = _checkoutSuccess.asStateFlow()

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSortBy(option: SortOption) {
        _sortBy.value = option
    }

    fun updateSelectedDesignerId(designerId: String?) {
        _selectedDesignerId.value = designerId ?: "All"
    }

    fun updateSelectedPriceRange(range: PriceRange) {
        _selectedPriceRange.value = range
    }

    fun setShippingCountry(country: String) {
        _shippingCountry.value = country
    }

    // Cart modification
    fun addToCart(productId: String, size: String, quantity: Int = 1) {
        viewModelScope.launch {
            repository.addToCart(productId, size, quantity)
        }
    }

    fun deleteCartItem(item: CartEntity) {
        viewModelScope.launch {
            repository.deleteCartItem(item)
        }
    }

    fun updateCartItemQuantity(item: CartEntity, increment: Boolean) {
        viewModelScope.launch {
            val newQty = if (increment) item.quantity + 1 else item.quantity - 1
            if (newQty <= 0) {
                repository.deleteCartItem(item)
            } else {
                repository.updateCartItem(item.copy(quantity = newQty))
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }

    // Toggle Favorite
    fun toggleFavorite(productId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(productId)
        }
    }

    // Is Product Favorite check Helper
    fun isProductFavorite(productId: String): Boolean {
        return favoriteIds.value.contains(productId)
    }

    // Trigger AI Stylist Advice
    fun askLumiStylist(prompt: String) {
        viewModelScope.launch {
            _isAiLoading.value = true
            _aiResponse.value = null
            val response = GeminiClient.generateStylingAdvice(prompt)
            _aiResponse.value = response
            _isAiLoading.value = false
        }
    }

    fun clearAiResponse() {
        _aiResponse.value = null
    }

    // Simulate complete checkout purchase order
    fun completeCheckout(name: String, email: String, city: String, address: String) {
        viewModelScope.launch {
            // Persist checkout state, clear cart
            repository.clearCart()
            _checkoutSuccess.value = true
        }
    }

    fun resetCheckoutStatus() {
        _checkoutSuccess.value = false
    }

    // Search product details
    fun getProductById(id: String): Product? {
        return repository.getProductById(id)
    }

    fun getDesignerById(id: String): Designer? {
        return repository.getDesignerById(id)
    }

    fun getProductsByDesigner(designerId: String): List<Product> {
        return repository.getProductsByDesigner(designerId)
    }
}
