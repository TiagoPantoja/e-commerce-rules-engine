package com.api.demo.Shared

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper

object JsonUtils {
    private val mapper = jacksonObjectMapper()

    fun <T> toJson(obj: T): String = mapper.writeValueAsString(obj)
    fun <T> fromJson(json: String, clazz: Class<T>): T = mapper.readValue(json, clazz)
}