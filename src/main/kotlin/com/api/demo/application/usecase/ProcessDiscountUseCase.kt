package com.api.demo.application.usecase

import com.api.demo.domain.model.DiscountContext
import com.api.demo.domain.repository.RuleHistoryRepository
import com.api.demo.infrastructure.rules.DroolsRuleEngine

import org.slf4j.LoggerFactory
import org.springframework.cache.annotation.Cacheable
import org.springframework.stereotype.Service

@Service
class ProcessDiscountUseCase(
    private val ruleEngine: DroolsRuleEngine,
    private val historyRepository: RuleHistoryRepository
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @Cacheable(value = ["discounts"], key = "#cartId", unless = "#result.discountPercentage == 0")
    fun execute(context: DiscountContext): DiscountContext {
        logger.info("Iniciando processamento de regras para o carrinho: ${context.cartId}")

        val result = ruleEngine.applyRules(context)

        historyRepository.saveExecution(result)

        logger.info("Regras aplicadas: ${result.appliedRules}. Desconto final: ${result.discountPercentage}%")
        return result
    }
}