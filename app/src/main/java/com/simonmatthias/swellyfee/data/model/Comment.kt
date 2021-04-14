package com.simonmatthias.swellyfee.data.model

import java.io.Serializable
import java.util.*

data class Comment(
    val authorId: String,
    val score: Double,
    val title: String,
    val description: String,
    val date: Date
) :Serializable
