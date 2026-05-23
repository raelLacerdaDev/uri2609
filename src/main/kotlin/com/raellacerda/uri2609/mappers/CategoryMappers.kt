package com.raellacerda.uri2609.mappers

import com.raellacerda.uri2609.dtos.AmountCategoryDto
import com.raellacerda.uri2609.projections.AmountByCategoryProjection

fun AmountByCategoryProjection.toDto() = AmountCategoryDto(name, amount)