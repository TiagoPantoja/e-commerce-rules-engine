package com.api.demo.domain.model

import java.math.BigDecimal
import java.time.LocalDateTime

data class DiscountContext(
    val userId: String,
    val cartId: String,
    val cartTotal: BigDecimal,
    val items: List<CartItem>,
    val userTags: Set<String>,
    var discountPercentage: BigDecimal = BigDecimal.ZERO,
    var appliedRules: MutableList<String> = mutableListOf(),
    val processedAt: LocalDateTime = LocalDateTime.now()
)