package com.api.demo.infrastructure.persistence

import jakarta.persistence.*

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "rule_execution_history")
class RuleHistoryEntity(
    @Id val id: UUID = UUID.randomUUID(),
    val cartId: String,
    val userId: String,
    val finalDiscount: BigDecimal,
    @ElementCollection val rulesApplied: List<String>,
    val createdAt: LocalDateTime = LocalDateTime.now()
)