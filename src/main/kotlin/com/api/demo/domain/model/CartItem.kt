package com.api.demo.domain.model

import java.math.BigDecimal

data class CartItem(
    val productId: String,
    val category: String,
    val price: BigDecimal,
    val quantity: Int
)