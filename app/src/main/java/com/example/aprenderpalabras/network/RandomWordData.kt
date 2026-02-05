package com.example.aprenderpalabras.network

import com.google.gson.annotations.SerializedName

data class RandomWordData(
    @SerializedName("data")
    val data: Data,
)

data class Data (
    @SerializedName("word")
    val word: String,
)

data class WordData(
    @SerializedName("data") val data: WordContent?,
    @SerializedName("ok") val ok: Boolean
)

data class WordContent(
    @SerializedName("word") val word: String?,
    @SerializedName("meanings") val meanings: List<MeaningItem>? // Es una lista []
)

data class MeaningItem(
    @SerializedName("senses") val senses: List<SenseItem>? // Es otra lista []
)

data class SenseItem(
    @SerializedName("description") val description: String?,
    @SerializedName("category") val category: String?
)