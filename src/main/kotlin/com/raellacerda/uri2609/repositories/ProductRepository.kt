package com.raellacerda.uri2609.repositories

import com.raellacerda.uri2609.entities.Product
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<Product, Long>