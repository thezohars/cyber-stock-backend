package com.cyberstock

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CyberStockApplication

fun main(args: Array<String>) {
    runApplication<CyberStockApplication>(*args)
}
