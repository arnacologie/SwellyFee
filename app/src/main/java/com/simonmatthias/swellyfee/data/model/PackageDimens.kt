package com.simonmatthias.swellyfee.data.model

import java.io.Serializable

data class PackageDimens(
    val weight: Int? = null,
    val height: Double? = null,
    val length: Double? = null,
    val width: Double? = null
) :Serializable