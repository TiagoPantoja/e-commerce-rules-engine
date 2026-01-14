package com.api.demo.application.usecase

import com.api.demo.domain.model.DiscountContext
import com.api.demo.domain.repository.RuleHistoryRepository
import com.api.demo.infrastructure.rules.DroolsRuleEngine

import io.mockk.*

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

import java.math.BigDecimal

class ProcessDiscountUseCaseTest {

    private val ruleEngine = mockk<DroolsRuleEngine>()
    private val historyRepository = mockk<RuleHistoryRepository>(relaxed = true)
    private val useCase = ProcessDiscountUseCase(ruleEngine, historyRepository)

    @Test
    fun `deve aplicar regras e salvar historico com sucesso`() {
        val context = DiscountContext(
            userId = "user-123",
            cartId = "cart-456",
            cartTotal = BigDecimal("600.00"),
            items = emptyList(),
            userTags = setOf("GOLD")
        )

        every { ruleEngine.applyRules(any()) } answers {
            val ctx = firstArg<DiscountContext>()
            ctx.discountPercentage = BigDecimal("10.0")
            ctx.appliedRules.add("GOLD_DISCOUNT")
            ctx
        }

        val result = useCase.execute(context)

        assertEquals(BigDecimal("10.0"), result.discountPercentage)
        assertTrue(result.appliedRules.contains("GOLD_DISCOUNT"))

        verify(exactly = 1) { historyRepository.saveExecution(any()) }

        verify(exactly = 1) { ruleEngine.applyRules(any()) }
    }

    @Test
    fun `nao deve falhar se o repositorio de historico lancar erro`() {
        val context = DiscountContext("u1", "c1", BigDecimal.TEN, emptyList(), emptySet())

        every { ruleEngine.applyRules(any()) } returns context
        every { historyRepository.saveExecution(any()) } throws RuntimeException("DB offline")

        assertDoesNotThrow {
            useCase.execute(context)
        }
    }
}