package com.api.demo.infrastructure.aws

import com.api.demo.application.usecase.ProcessDiscountUseCase
import com.api.demo.domain.model.CartItem
import com.api.demo.domain.model.DiscountContext

import io.awspring.cloud.sqs.annotation.SqsListener

import org.springframework.stereotype.Component

@Component
class SqsCartListener(private val useCase: ProcessDiscountUseCase) {

    @SqsListener("ecommerce-cart-events")
    fun onMessage(event: CartEventMessage) {
        val context = DiscountContext(
            userId = event.userId,
            cartId = event.cartId,
            cartTotal = event.total,
            items = event.items,
            userTags = event.tags
        )
        useCase.execute(context)
    }
}

data class CartEventMessage(
    val userId: String,
    val cartId: String,
    val total: java.math.BigDecimal,
    val items: List<CartItem>,
    val tags: Set<String>
)