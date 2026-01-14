package com.api.demo.infrastructure.rules

import com.api.demo.domain.model.DiscountContext

import org.kie.api.runtime.KieContainer
import org.springframework.stereotype.Component

@Component
class DroolsRuleEngine(private val kieContainer: KieContainer) {

    fun applyRules(context: DiscountContext): DiscountContext {
        val session = kieContainer.newKieSession()
        try {
            session.insert(context)
            session.fireAllRules()
        } finally {
            session.dispose()
        }
        return context
    }
}