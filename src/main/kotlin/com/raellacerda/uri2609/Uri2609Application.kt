package com.raellacerda.uri2609

import com.raellacerda.uri2609.mappers.toDto
import com.raellacerda.uri2609.repositories.CategoryRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class Uri2609Application(private val categoryRepository: CategoryRepository) : CommandLineRunner {
    override fun run(vararg args: String) {

        val result = categoryRepository.amountByCategory().map { it.toDto() }
        println("SQL")
        for (category in result) {
            println("${category.name} - ${category.amount}")
        }

        println()

        val result2 = categoryRepository.amountByCategoryJPQL()
        println("JPQL")
        for (category in result2) {
            println("${category.name} - ${category.amount}")
        }

    }

}

fun main(args: Array<String>) {
    runApplication<Uri2609Application>(*args)
}
