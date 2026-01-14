package com.api.demo.domain.repository

import com.api.demo.domain.model.DiscountContext
import com.api.demo.infrastructure.persistence.RuleHistoryEntity

interface RuleHistoryRepository {
    fun saveExecution(context: DiscountContext)
    fun findByCartId(cartId: String): List<RuleHistoryEntity>
}