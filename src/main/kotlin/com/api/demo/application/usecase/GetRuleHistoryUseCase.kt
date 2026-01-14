package com.api.demo.application.usecase

import com.api.demo.domain.repository.RuleHistoryRepository
import com.api.demo.infrastructure.persistence.RuleHistoryEntity

import org.springframework.stereotype.Service

@Service
class GetRuleHistoryUseCase(private val repository: RuleHistoryRepository) {

    fun execute(cartId: String): List<RuleHistoryEntity> {
        return repository.findByCartId(cartId)
    }
}