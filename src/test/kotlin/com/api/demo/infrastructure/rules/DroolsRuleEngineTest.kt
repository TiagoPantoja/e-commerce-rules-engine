package com.api.demo.infrastructure.rules

import com.api.demo.domain.model.DiscountContext

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.junit.jupiter.api.Assertions.assertEquals

import java.math.BigDecimal

@SpringBootTest
class DroolsRuleEngineTest {

    @Autowired
    private lateinit var ruleEngine: DroolsRuleEngine

    @Test
    fun `deve aplicar desconto de 10 por cento para clientes GOLD`() {
        val context = DiscountContext(
            userId = "1", cartId = "1",
            cartTotal = BigDecimal("100.00"),
            items = emptyList(),
            userTags = setOf("GOLD")
        )

        val result = ruleEngine.applyRules(context)

        assertEquals(BigDecimal("10.0"), result.discountPercentage)
    }
}