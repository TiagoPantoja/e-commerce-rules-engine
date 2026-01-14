    package com.api.demo.infrastructure.web

    import com.api.demo.application.usecase.ProcessDiscountUseCase
    import com.api.demo.domain.model.DiscountContext
    import com.api.demo.domain.repository.RuleHistoryRepository
    import com.api.demo.infrastructure.config.DroolsConfig
    import com.api.demo.infrastructure.persistence.RuleHistoryEntity

    import org.springframework.http.ResponseEntity
    import org.springframework.web.bind.annotation.*

    import com.api.demo.application.usecase.GetRuleHistoryUseCase // Import do novo UseCase
    import org.springframework.web.bind.annotation.*

    @RestController
    @RequestMapping("/api/v1/rules")
    class RuleController(
        private val processDiscountUseCase: ProcessDiscountUseCase,
        private val getRuleHistoryUseCase: GetRuleHistoryUseCase,
        private val droolsConfig: DroolsConfig
    ) {

        @PostMapping("/calculate")
        fun calculate(@RequestBody context: DiscountContext): ResponseEntity<DiscountContext> {
            return ResponseEntity.ok(processDiscountUseCase.execute(context))
        }

        @GetMapping("/history/{cartId}")
        fun getHistory(@PathVariable cartId: String): ResponseEntity<List<RuleHistoryEntity>> {
            return ResponseEntity.ok(getRuleHistoryUseCase.execute(cartId))
        }

        @PostMapping("/reload")
        fun reloadRules(): ResponseEntity<String> {
            droolsConfig.kieContainer()
            return ResponseEntity.ok("Regras recarregadas com sucesso!")
        }
    }