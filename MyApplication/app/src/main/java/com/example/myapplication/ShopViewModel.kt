package com.example.myapplication

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val category: String,
    val imageRes: String,
    val description: String,
    val discount: Int = 0,
    val isNew: Boolean = false,
    val specifications: Map<String, String> = emptyMap()
)

data class Category(
    val name: String,
    val icon: String,
    val emoji: String = ""
)

class ShopViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = UserPreferencesRepository(application)

    val userState: StateFlow<UserState> = repository.userState.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), UserState()
    )

    // 👔 42 ТОВАРА ЖЕНСКОЙ ОДЕЖДЫ ПО 6 КАТЕГОРИЯМ
    val products = listOf(
        // ==================== 👗 ПЛАТЬЯ (7 шт) ====================
        Product(
            id = "1", name = "Платье «Весна»", price = 4990.0, category = "Платья",
            imageRes = "dress_spring", description = "Лёгкое платье из хлопка с цветочным принтом",
            discount = 15, isNew = true,
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "100% хлопок", "Длина" to "Миди", "Рукав" to "Короткий")
        ),
        Product(
            id = "2", name = "Платье «Вечернее»", price = 8990.0, category = "Платья",
            imageRes = "dress_evening", description = "Элегантное вечернее платье макси",
            specifications = mapOf("Размер" to "S-L", "Материал" to "Шёлк", "Длина" to "Макси", "Цвет" to "Чёрный")
        ),
        Product(
            id = "3", name = "Платье «Коктейль»", price = 6490.0, category = "Платья",
            imageRes = "dress_cocktail", description = "Коктейльное платье с открытыми плечами",
            isNew = true,
            specifications = mapOf("Размер" to "XS-M", "Материал" to "Атлас", "Длина" to "Мини")
        ),
        Product(
            id = "4", name = "Платье «Офис»", price = 5490.0, category = "Платья",
            imageRes = "dress_office", description = "Строгое платье-футляр для офиса",
            discount = 10,
            specifications = mapOf("Размер" to "S-XL", "Материал" to "Полиэстер", "Длина" to "Колени")
        ),
        Product(
            id = "5", name = "Платье «Бохо»", price = 5990.0, category = "Платья",
            imageRes = "dress_boho", description = "Свободное платье в стиле бохо",
            specifications = mapOf("Размер" to "S-L", "Материал" to "Вискоза", "Принт" to "Этнический")
        ),
        Product(
            id = "6", name = "Платье «Минимал»", price = 4490.0, category = "Платья",
            imageRes = "dress_minimal", description = "Базовое платье прямого кроя",
            isNew = true,
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Хлопок", "Цвет" to "Бежевый")
        ),
        Product(
            id = "7", name = "Платье «Премиум»", price = 12990.0, category = "Платья",
            imageRes = "dress_premium", description = "Дизайнерское платье из коллекции",
            discount = 20,
            specifications = mapOf("Размер" to "S-M", "Материал" to "Шёлк + кружево", "Коллекция" to "Весна 2026")
        ),

        // ==================== 🤵 КОСТЮМЫ (7 шт) ====================
        Product(
            id = "8", name = "Костюм «Офис»", price = 8990.0, category = "Костюмы",
            imageRes = "suit_office", description = "Деловой костюм с брюками",
            isNew = true,
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Полиэстер", "Цвет" to "Чёрный", "Состав" to "Пиджак + брюки")
        ),
        Product(
            id = "9", name = "Костюм «Твид»", price = 12990.0, category = "Костюмы",
            imageRes = "suit_tweed", description = "Твидовый костюм в стиле Шанель",
            discount = 15,
            specifications = mapOf("Размер" to "S-L", "Материал" to "Твид", "Состав" to "Пиджак + юбка")
        ),
        Product(
            id = "10", name = "Костюм «Классик»", price = 9990.0, category = "Костюмы",
            imageRes = "suit_classic", description = "Классический брючный костюм",
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Шерсть", "Цвет" to "Тёмно-синий", "Состав" to "Пиджак + брюки")
        ),
        Product(
            id = "11", name = "Костюм «Премиум»", price = 18990.0, category = "Костюмы",
            imageRes = "suit_premium", description = "Итальянский костюм из шерсти",
            isNew = true,
            specifications = mapOf("Размер" to "S-M", "Материал" to "100% шерсть", "Производство" to "Италия")
        ),
        Product(
            id = "12", name = "Костюм «Спорт»", price = 6990.0, category = "Костюмы",
            imageRes = "suit_sport", description = "Спортивный трикотажный костюм",
            discount = 10,
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Хлопок + эластан", "Состав" to "Кофта + брюки")
        ),
        Product(
            id = "13", name = "Костюм «Лён»", price = 7990.0, category = "Костюмы",
            imageRes = "suit_linen", description = "Льняной костюм на лето",
            isNew = true,
            specifications = mapOf("Размер" to "S-XL", "Материал" to "100% лён", "Цвет" to "Бежевый")
        ),
        Product(
            id = "14", name = "Костюм «Вечерний»", price = 15990.0, category = "Костюмы",
            imageRes = "suit_evening", description = "Элегантный вечерний костюм",
            discount = 20,
            specifications = mapOf("Размер" to "XS-L", "Материал" to "Атлас", "Цвет" to "Бордовый", "Состав" to "Пиджак + брюки")
        ),

        // ==================== 👖 ДЖИНСЫ И БРЮКИ (7 шт) ====================
        Product(
            id = "15", name = "Джинсы «Скинни»", price = 3990.0, category = "Джинсы и брюки",
            imageRes = "jeans_skinny", description = "Облегающие джинсы скинни",
            isNew = true,
            specifications = mapOf("Размер" to "25-32", "Материал" to "Деним 98% хлопок", "Посадка" to "Высокая")
        ),
        Product(
            id = "16", name = "Джинсы «Мом»", price = 4490.0, category = "Джинсы и брюки",
            imageRes = "jeans_mom", description = "Джинсы мом свободного кроя",
            discount = 15,
            specifications = mapOf("Размер" to "25-32", "Материал" to "Деним", "Посадка" to "Средняя")
        ),
        Product(
            id = "17", name = "Брюки «Классик»", price = 3490.0, category = "Джинсы и брюки",
            imageRes = "pants_classic", description = "Классические брюки со стрелками",
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Шерсть", "Цвет" to "Чёрный")
        ),
        Product(
            id = "18", name = "Брюки «Палаццо»", price = 3990.0, category = "Джинсы и брюки",
            imageRes = "pants_palazzo", description = "Широкие брюки палаццо",
            isNew = true,
            specifications = mapOf("Размер" to "S-L", "Материал" to "Вискоза", "Длина" to "Пол")
        ),
        Product(
            id = "19", name = "Джинсы «Прямые»", price = 4290.0, category = "Джинсы и брюки",
            imageRes = "jeans_straight", description = "Прямые джинсы классического кроя",
            discount = 10,
            specifications = mapOf("Размер" to "25-32", "Материал" to "Деним", "Цвет" to "Синий")
        ),
        Product(
            id = "20", name = "Брюки «Спорт»", price = 2490.0, category = "Джинсы и брюки",
            imageRes = "pants_sport", description = "Спортивные брюки джоггеры",
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Хлопок + эластан")
        ),
        Product(
            id = "21", name = "Брюки «Лён»", price = 3790.0, category = "Джинсы и брюки",
            imageRes = "pants_linen", description = "Льняные брюки на лето",
            isNew = true,
            specifications = mapOf("Размер" to "S-XL", "Материал" to "100% лён", "Цвет" to "Бежевый")
        ),

        // ==================== 🧥 ВЕРХНЯЯ ОДЕЖДА (7 шт) ====================
        Product(
            id = "22", name = "Пальто «Классик»", price = 12990.0, category = "Верхняя одежда",
            imageRes = "coat_classic", description = "Классическое шерстяное пальто",
            isNew = true,
            specifications = mapOf("Размер" to "S-XL", "Материал" to "80% шерсть", "Длина" to "Миди", "Сезон" to "Осень/Весна")
        ),
        Product(
            id = "23", name = "Куртка «Косуха»", price = 8990.0, category = "Верхняя одежда",
            imageRes = "jacket_biker", description = "Кожаная куртка-косуха",
            discount = 20,
            specifications = mapOf("Размер" to "XS-L", "Материал" to "Экокожа", "Цвет" to "Чёрный")
        ),
        Product(
            id = "24", name = "Пуховик «Зима»", price = 9990.0, category = "Верхняя одежда",
            imageRes = "jacket_puffer", description = "Тёплый пуховик оверсайз",
            specifications = mapOf("Размер" to "S-XL", "Утеплитель" to "Пух 90%", "Длина" to "Миди")
        ),
        Product(
            id = "25", name = "Тренч «Бежевый»", price = 7490.0, category = "Верхняя одежда",
            imageRes = "coat_trench", description = "Классический бежевый тренч",
            isNew = true,
            specifications = mapOf("Размер" to "XS-XL", "Материал" to "Хлопок", "Длина" to "Колени")
        ),
        Product(
            id = "26", name = "Жакет «Твид»", price = 6990.0, category = "Верхняя одежда",
            imageRes = "jacket_tweed", description = "Жакет из твида в стиле Шанель",
            discount = 15,
            specifications = mapOf("Размер" to "S-M", "Материал" to "Твид", "Подкладка" to "Шёлк")
        ),
        Product(
            id = "27", name = "Ветровка «Спорт»", price = 4990.0, category = "Верхняя одежда",
            imageRes = "jacket_windbreaker", description = "Лёгкая ветровка",
            specifications = mapOf("Размер" to "XS-L", "Материал" to "Полиэстер", "Водостойкость" to "Да")
        ),
        Product(
            id = "28", name = "Шуба «Эко»", price = 15990.0, category = "Верхняя одежда",
            imageRes = "coat_fur", description = "Шуба из эко-меха",
            isNew = true,
            specifications = mapOf("Размер" to "S-L", "Материал" to "Эко-мех", "Длина" to "Миди")
        ),

        // ==================== 👠 ОБУВЬ (7 шт) ====================
        Product(
            id = "29", name = "Туфли «Классик»", price = 5990.0, category = "Обувь",
            imageRes = "shoes_classic", description = "Классические туфли на каблуке",
            isNew = true,
            specifications = mapOf("Размер" to "35-41", "Материал" to "Натуральная кожа", "Каблук" to "8 см")
        ),
        Product(
            id = "30", name = "Кроссовки «Спорт»", price = 4990.0, category = "Обувь",
            imageRes = "shoes_sneakers", description = "Белые кроссовки",
            discount = 10,
            specifications = mapOf("Размер" to "36-42", "Материал" to "Кожа + текстиль", "Подошва" to "Резина")
        ),
        Product(
            id = "31", name = "Ботильоны «Осень»", price = 6990.0, category = "Обувь",
            imageRes = "shoes_ankle", description = "Кожаные ботильоны на молнии",
            specifications = mapOf("Размер" to "36-41", "Материал" to "Натуральная кожа", "Сезон" to "Осень")
        ),
        Product(
            id = "32", name = "Балетки «Удобные»", price = 2990.0, category = "Обувь",
            imageRes = "shoes_ballet", description = "Мягкие балетки на каждый день",
            isNew = true,
            specifications = mapOf("Размер" to "35-41", "Материал" to "Замша", "Цвет" to "Бежевый")
        ),
        Product(
            id = "33", name = "Сапоги «Зима»", price = 8990.0, category = "Обувь",
            imageRes = "shoes_boots", description = "Тёплые зимние сапоги",
            discount = 15,
            specifications = mapOf("Размер" to "36-41", "Материал" to "Кожа", "Утеплитель" to "Мех")
        ),
        Product(
            id = "34", name = "Лоферы «Офис»", price = 4490.0, category = "Обувь",
            imageRes = "shoes_loafers", description = "Кожаные лоферы",
            specifications = mapOf("Размер" to "35-41", "Материал" to "Натуральная кожа", "Цвет" to "Чёрный")
        ),
        Product(
            id = "35", name = "Сандалии «Лето»", price = 3490.0, category = "Обувь",
            imageRes = "shoes_sandals", description = "Летние сандалии на плоской подошве",
            isNew = true,
            specifications = mapOf("Размер" to "36-41", "Материал" to "Кожа", "Сезон" to "Лето")
        ),

        // ==================== 👜 АКСЕССУАРЫ (7 шт) ====================
        Product(
            id = "36", name = "Сумка «Тоут»", price = 4990.0, category = "Аксессуары",
            imageRes = "bag_tote", description = "Вместительная сумка-тоут",
            isNew = true,
            specifications = mapOf("Материал" to "Натуральная кожа", "Размер" to "35×30 см", "Цвет" to "Чёрный")
        ),
        Product(
            id = "37", name = "Сумка «Кросс-боди»", price = 3490.0, category = "Аксессуары",
            imageRes = "bag_crossbody", description = "Маленькая сумка через плечо",
            discount = 10,
            specifications = mapOf("Материал" to "Экокожа", "Размер" to "20×15 см", "Ремень" to "Регулируемый")
        ),
        Product(
            id = "38", name = "Шарф «Шёлк»", price = 2490.0, category = "Аксессуары",
            imageRes = "scarf_silk", description = "Шёлковый платок с принтом",
            specifications = mapOf("Материал" to "100% шёлк", "Размер" to "90×90 см", "Принт" to "Геометрия")
        ),
        Product(
            id = "39", name = "Ремень «Классик»", price = 1990.0, category = "Аксессуары",
            imageRes = "belt_classic", description = "Кожаный ремень с пряжкой",
            isNew = true,
            specifications = mapOf("Материал" to "Натуральная кожа", "Длина" to "85-105 см", "Цвет" to "Чёрный")
        ),
        Product(
            id = "40", name = "Солнцезащитные очки", price = 2990.0, category = "Аксессуары",
            imageRes = "glasses_sunglasses", description = "Стильные очки «Авиатор»",
            discount = 15,
            specifications = mapOf("Оправа" to "Металл", "Линзы" to "Поляризация", "Защита" to "UV400")
        ),
        Product(
            id = "41", name = "Шляпа «Фетр»", price = 3490.0, category = "Аксессуары",
            imageRes = "hat_felt", description = "Фетровая шляпа с лентой",
            specifications = mapOf("Материал" to "Фетр", "Размер" to "56-58", "Цвет" to "Бежевый")
        ),
        Product(
            id = "42", name = "Клатч «Вечерний»", price = 3990.0, category = "Аксессуары",
            imageRes = "bag_clutch", description = "Вечерний клатч со стразами",
            isNew = true,
            specifications = mapOf("Материал" to "Атлас + стразы", "Размер" to "25×12 см", "Цепочка" to "Съёмная")
        )
    )

    // 📂 НОВЫЕ КАТЕГОРИИ ОДЕЖДЫ
    val categories = listOf(
        Category("Платья", "dress_spring", "👗"),
        Category("Костюмы", "suit_office", "🤵"),
        Category("Джинсы и брюки", "jeans_skinny", ""),
        Category("Верхняя одежда", "coat_classic", "🧥"),
        Category("Обувь", "shoes_classic", "👠"),
        Category("Аксессуары", "bag_tote", "👜")
    )

    val favorites = mutableStateListOf<String>()
    val recentlyViewed = mutableStateListOf<Product>()

    fun getProductsByCategory(category: String): List<Product> {
        return products.filter { it.category == category }
    }

    fun toggleFavorite(productId: String) {
        if (favorites.contains(productId)) {
            favorites.remove(productId)
        } else {
            favorites.add(productId)
        }
    }

    fun isFavorite(productId: String): Boolean {
        return favorites.contains(productId)
    }

    fun addRecentlyViewed(product: Product) {
        recentlyViewed.removeAll { it.id == product.id }
        recentlyViewed.add(0, product)
        if (recentlyViewed.size > 10) {
            recentlyViewed.removeAt(recentlyViewed.lastIndex)
        }
    }

    val cart = mutableStateListOf<Product>()
    val cartTotal: Double get() = cart.sumOf { it.price }

    fun addToCart(product: Product) {
        if (cart.none { it.id == product.id }) cart.add(product)
    }

    fun removeFromCart(product: Product) {
        cart.remove(product)
    }

    fun getProductById(id: String): Product? = products.find { it.id == id }

    fun getDiscountedProducts(): List<Product> {
        return products.filter { it.discount > 0 }
    }

    fun getNewProducts(): List<Product> {
        return products.filter { it.isNew }
    }

    fun login(name: String, email: String) {
        viewModelScope.launch { repository.login(name, email) }
    }

    fun logout() {
        viewModelScope.launch { repository.logout() }
        cart.clear()
    }
}