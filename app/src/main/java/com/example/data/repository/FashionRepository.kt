package com.example.data.repository

import com.example.data.db.AppDatabase
import com.example.data.db.CartEntity
import com.example.data.db.FavoriteEntity
import com.example.data.model.Designer
import com.example.data.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FashionRepository(private val db: AppDatabase) {

    // Mock Designer Data
    private val designers = listOf(
        Designer(
            id = "sarah_diouf",
            name = "Sarah Diouf",
            brandName = "Tongoro",
            country = "Senegal",
            city = "Dakar",
            bio = "Sarah Diouf launched Tongoro in 2016 to celebrate African craftsmanship. Handcrafted in Senegal, Tongoro's voluminous silhouettes and bold prints have taken the global stage, worn by icons like Beyoncé. The brand focuses on developing retail production on the continent.",
            specialties = listOf("Linen Mastery", "Voluminous Cuts", "Bold Monochromes"),
            imageUrl = "sarah"
        ),
        Designer(
            id = "christie_brown",
            name = "Christie Brown",
            brandName = "Christie Brown",
            country = "Ghana",
            city = "Accra",
            bio = "Christie Brown is an award-winning Ghanaian luxury brand founded in 2008 by Aisha Ayensu. The brand is designed for the modern woman seeking a true statement of African pride, beautifully fusing traditional wax prints with modern haute couture shapes.",
            specialties = listOf("Neo-African Luxury", "Wax Print Corsetry", "Asymmetric Silhouettes"),
            imageUrl = "christie"
        ),
        Designer(
            id = "lisa_folawiyo",
            name = "Lisa Folawiyo",
            brandName = "Lisa Folawiyo Studio",
            country = "Nigeria",
            city = "Lagos",
            bio = "Lisa Folawiyo transformed traditional Ankara fabrics into luxury ready-to-wear through embellishment, custom design, and modern tailoring. Each piece is hand-beaded and sequinned by Lagosian artisans, taking up to 120 hours to complete.",
            specialties = listOf("Ankara Embellishment", "Intricate Beading", "Mixed Textiles"),
            imageUrl = "lisa"
        ),
        Designer(
            id = "deola_sagoe",
            name = "Deola Sagoe",
            brandName = "House of Deola",
            country = "Nigeria",
            city = "Lagos",
            bio = "A visionary in African Haute Couture, Deola Sagoe is internationally acclaimed for her breathtaking creations. She revolutionized structural Hand-woven Aso-Oke dress design through her Komole range, treating design as a celebration of heritage.",
            specialties = listOf("Haute Couture", "Architectural Aso-Oke", "Heritage Komole"),
            imageUrl = "deola"
        ),
        Designer(
            id = "sindiso_khumalo",
            name = "Sindiso Khumalo",
            brandName = "Sindiso Khumalo",
            country = "South Africa",
            city = "Cape Town",
            bio = "Sindiso Khumalo is a sustainable luxury textile designer who creates hand-woven fabrications with traditional storytelling prints. Winner of the prestigious GCFA Independent Designer Award, her clothes reflect natural South African histories.",
            specialties = listOf("Sustainable Weaves", "Storytelling Textiles", "Organic Handwoven Cottons"),
            imageUrl = "sindiso"
        )
    )

    // Mock Product Data
    private val products = listOf(
        Product(
            id = "p1",
            name = "Zola Voluminous Linen Dress",
            designerId = "sarah_diouf",
            designerName = "Tongoro",
            priceUSD = 220.0,
            description = "Iconic wide-sleeved daily luxury. Features an elegant boat neck, voluminous sleeves, and a trailing longline hem crafted from pure Senegalese black linen with custom abstract white hand-drawn brushstrokes.",
            category = "Dresses",
            fabrics = listOf("100% African Linen", "Hand-Dyed Ink"),
            sizes = listOf("S", "M", "L", "XL"),
            rating = 4.9,
            imageUrl = "zola"
        ),
        Product(
            id = "p2",
            name = "Kente Silk Tiered Gala Gown",
            designerId = "christie_brown",
            designerName = "Christie Brown",
            priceUSD = 480.0,
            description = "A magnificent tiered masterpiece fit for high-end galas. Crafted from authentic handwoven Ghanaian orange and gold Kente trims integrated with luxurious black silk-organza ruffled tiers.",
            category = "Gowns",
            fabrics = listOf("Pure Silk Organza", "Handwoven Ghanaian Kente"),
            sizes = listOf("S", "M", "L"),
            rating = 5.0,
            imageUrl = "gala"
        ),
        Product(
            id = "p3",
            name = "Sequin Ankara Midi Co-Ord",
            designerId = "lisa_folawiyo",
            designerName = "Lisa Folawiyo Studio",
            priceUSD = 350.0,
            description = "A spectacular two-piece set featuring a tailored wrap blouse and matching pencil midi skirt. Made from custom-designed teal Ankara, hand-embellished by Lagosian artisans with dozens of shimmering sequins.",
            category = "Co-ords",
            fabrics = listOf("Teal Ankara Cotton", "Premium Hand-stuffed Sequins"),
            sizes = listOf("S", "M", "L"),
            rating = 4.8,
            imageUrl = "sequin"
        ),
        Product(
            id = "p4",
            name = "Adire Indigo Silk Shift Midi",
            designerId = "deola_sagoe",
            designerName = "House of Deola",
            priceUSD = 290.0,
            description = "An easy-fitting luxury dress celebrating West African heritage. This shift dress features a structured neckband, hand-dyed Yoruba Indigo Adire motifs on premium breathable mulberry silk.",
            category = "Dresses",
            fabrics = listOf("100% Hand-Dyed Adire Silk"),
            sizes = listOf("S", "M", "L", "XL"),
            rating = 4.7,
            imageUrl = "adire"
        ),
        Product(
            id = "p5",
            name = "Safari Utility Linen Jumpsuit",
            designerId = "sarah_diouf",
            designerName = "Tongoro",
            priceUSD = 185.0,
            description = "The ultimate utility luxury garment. Designed for comfort and effortless travel, compiled from breathable cream-colored organic linen, complete with structural brass loops forged in Dakar.",
            category = "Jumpsuits",
            fabrics = listOf("Cream Organic Linen", "Forged Dakar Brass Hardware"),
            sizes = listOf("S", "M", "L", "XL"),
            rating = 4.6,
            imageUrl = "safari"
        ),
        Product(
            id = "p6",
            name = "Flora Hand-Spun Cotton Robe",
            designerId = "sindiso_khumalo",
            designerName = "Sindiso Khumalo",
            priceUSD = 260.0,
            description = "An exquisite loungelike luxury robe that transition easily to streetwear. Emblazoned with custom watercolor South African flora print, handmade using GOTS-certified organic cotton.",
            category = "Outerwear",
            fabrics = listOf("GOTS Organic Hand-spun Cotton", "Natural Watercolor Pigment"),
            sizes = listOf("S", "M", "L"),
            rating = 4.9,
            imageUrl = "flora"
        ),
        Product(
            id = "p7",
            name = "Royal Aso-Oke Statement Dress",
            designerId = "deola_sagoe",
            designerName = "House of Deola",
            priceUSD = 520.0,
            description = "Architectural excellence. Features Deola Sagoe's signature structured bodice constructed from handloomed magenta-pink and metallic-bronze yarn Aso-Oke. Celebrates Yoruba royalty in every seam.",
            category = "Gowns",
            fabrics = listOf("Hand-loomed Silk Aso-Oke", "Metallic Lurex Yarn"),
            sizes = listOf("S", "M", "L"),
            rating = 5.0,
            imageUrl = "royal"
        ),
        Product(
            id = "p8",
            name = "Asymmetrical Ochre Satin Drape",
            designerId = "christie_brown",
            designerName = "Christie Brown",
            priceUSD = 310.0,
            description = "An incredibly flattering, flowy luxury gown. Showcases a deep ochre rich satin cowl, asymmetric hem drape, and Ghanaian gold-threaded embroidery on the shoulder-back panel.",
            category = "Dresses",
            fabrics = listOf("Premium Liquid Satin", "Gold Lame Embroidery Thread"),
            sizes = listOf("S", "M", "L", "XL"),
            rating = 4.7,
            imageUrl = "ochre"
        ),
        Product(
            id = "p9",
            name = "Marrakech Sunset Cotton Gown",
            designerId = "sindiso_khumalo",
            designerName = "Sindiso Khumalo",
            priceUSD = 245.0,
            description = "Crafted for warm twilight galas. A vibrant coral and sunset red tiered maxi dress, made from lightweight cotton poplin with fine pintucking along the waist and back button fasteners.",
            category = "Dresses",
            fabrics = listOf("Sustainable cotton poplin"),
            sizes = listOf("S", "M", "L", "XL"),
            rating = 4.8,
            imageUrl = "sunset"
        )
    )

    // Product Queries
    fun getProducts(): List<Product> = products
    fun getProductById(id: String): Product? = products.find { it.id == id }
    fun getProductsByDesigner(designerId: String): List<Product> = products.filter { it.designerId == designerId }
    fun getCategories(): List<String> = listOf("All", "Dresses", "Gowns", "Co-ords", "Jumpsuits", "Outerwear")

    // Designer Queries
    fun getDesigners(): List<Designer> = designers
    fun getDesignerById(id: String): Designer? = designers.find { id == it.id }

    // --- Cart Database Operations ---
    val cartItems: Flow<List<CartEntity>> = db.cartDao().getCartItems()

    suspend fun addToCart(productId: String, size: String, quantity: Int = 1) {
        val product = getProductById(productId) ?: return
        val cartEntity = CartEntity(
            productId = product.id,
            productName = product.name,
            designerName = product.designerName,
            priceUSD = product.priceUSD,
            size = size,
            quantity = quantity
        )
        db.cartDao().insertCartItem(cartEntity)
    }

    suspend fun deleteCartItem(item: CartEntity) {
        db.cartDao().deleteCartItem(item)
    }

    suspend fun updateCartItem(item: CartEntity) {
        db.cartDao().updateCartItem(item)
    }

    suspend fun clearCart() {
        db.cartDao().clearCart()
    }

    // --- Favorites Database Operations ---
    val favoriteItems: Flow<List<FavoriteEntity>> = db.favoritesDao().getFavorites()

    fun isFavorite(productId: String): Flow<Boolean> {
        return db.favoritesDao().isFavoriteFlow(productId)
    }

    suspend fun toggleFavorite(productId: String) {
        val isFav = db.favoritesDao().isFavoriteDirect(productId)
        if (isFav) {
            db.favoritesDao().removeFavorite(FavoriteEntity(productId))
        } else {
            db.favoritesDao().addFavorite(FavoriteEntity(productId))
        }
    }
}
