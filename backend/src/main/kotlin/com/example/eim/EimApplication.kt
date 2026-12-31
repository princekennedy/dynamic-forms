package com.example.eim

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class EimApplication

fun main(args: Array<String>) {
	runApplication<EimApplication>(*args)
}
