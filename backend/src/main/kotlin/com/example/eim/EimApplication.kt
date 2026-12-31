package com.example.eim

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableAsync

@SpringBootApplication
@EnableAsync
class EimApplication

fun main(args: Array<String>) {
	runApplication<EimApplication>(*args)
}
