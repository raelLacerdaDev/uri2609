package com.raellacerda.uri2609.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import lombok.EqualsAndHashCode

@Entity
@Table(name = "categories")
@EqualsAndHashCode
class Category (
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val name: String,
    @OneToMany(mappedBy = "category")
    private val _products: MutableList<Product> = mutableListOf(),
) {
    val products: List<Product> get() = _products.toList()
}