package com.api.demo.infrastructure.persistence

import com.api.demo.domain.model.DiscountContext
import com.api.demo.domain.repository.RuleHistoryRepository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

import java.util.UUID

interface JpaRuleHistoryRepository : JpaRepository<RuleHistoryEntity, UUID> {
    fun findAllByCartId(cartId: String): List<RuleHistoryEntity>
}

@Repository
class RuleHistoryRepositoryImpl(
    private val jpaRepository: JpaRuleHistoryRepository
) : RuleHistoryRepository {

    override fun saveExecution(context: DiscountContext) {
        val entity = RuleHistoryEntity(
            cartId = context.cartId,
            userId = context.userId,
            finalDiscount = context.discountPercentage,
            rulesApplied = context.appliedRules.toList() // Garante uma cópia da lista
        )
        jpaRepository.save(entity)
    }

    override fun findByCartId(cartId: String): List<RuleHistoryEntity> {
        return jpaRepository.findAllByCartId(cartId)
    }
}