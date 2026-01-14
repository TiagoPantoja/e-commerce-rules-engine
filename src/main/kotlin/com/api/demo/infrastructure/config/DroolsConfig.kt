package com.api.demo.infrastructure.config

import org.kie.api.KieServices
import org.kie.api.runtime.KieContainer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class DroolsConfig {
    @Bean
    fun kieContainer(): KieContainer {
        val kieServices = KieServices.Factory.get()
        val kieFileSystem = kieServices.newKieFileSystem()

        kieFileSystem.write(kieServices.resources.newClassPathResource("rules/discounts.drl"))

        val kieBuilder = kieServices.newKieBuilder(kieFileSystem)
        kieBuilder.buildAll()
        return kieServices.newKieContainer(kieServices.repository.defaultReleaseId)
    }
}