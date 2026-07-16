package com.jimaras199.goh.domain.model

import java.time.LocalDate

data class Opportunity(
    val id: Long = 0,
    val title: String,
    val url: String,
    val publishedDate: LocalDate,
    val source: OpportunitySource
)