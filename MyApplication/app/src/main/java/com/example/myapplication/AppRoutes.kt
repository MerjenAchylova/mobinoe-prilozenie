package com.example.myapplication

object AppRoutes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val CATEGORIES = "categories"  // ✅ Новый маршрут
    const val CATALOG = "catalog/{category}"  // ✅ С параметром
    const val DETAIL = "detail/{id}"
    const val CART = "cart"
    const val PROFILE = "profile"

    fun catalogRoute(category: String) = "catalog/$category"
    fun detailRoute(id: String) = "detail/$id"
}