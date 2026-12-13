package com.example.nookink.model

import java.util.UUID

data class Decoracion(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val resId: Int? = null,
    val url: String? = null
)
