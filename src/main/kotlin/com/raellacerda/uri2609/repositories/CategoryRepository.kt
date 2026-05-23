package com.raellacerda.uri2609.repositories

import com.raellacerda.uri2609.dtos.AmountCategoryDto
import com.raellacerda.uri2609.entities.Category
import com.raellacerda.uri2609.projections.AmountByCategoryProjection
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface CategoryRepository : JpaRepository<Category, Long> {

    @Query(
        nativeQuery = true,
        value = """
            SELECT c.name, SUM(p.amount) as amount
            FROM categories c
            INNER JOIN products p on p.id_categories = c.id
            GROUP BY c.name;
        """
    )
    fun amountByCategory(): List<AmountByCategoryProjection>

    @Query("SELECT obj.category.name, SUM(obj.amount) FROM Product obj GROUP BY obj.category.name")
    fun amountByCategoryJPQL(): List<AmountCategoryDto>

}