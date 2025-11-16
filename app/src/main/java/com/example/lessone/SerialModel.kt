package com.example.lessone

import java.io.Serializable

data class SerialModel(
    val img: String,
    val name: String,
    val episode: String,
    val date: String,
): Serializable