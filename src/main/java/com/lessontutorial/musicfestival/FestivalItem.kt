package com.lessontutorial.musicfestival

import androidx.annotation.DrawableRes

sealed class FestivalItem {

    data class DayHeader(
        val title: String,
        val date: String
    ) : FestivalItem()

    data class Headliner(
        val name: String,
        val genre: String,
        val stage: String,
        val time: String,
        @DrawableRes val imageRes: Int,
        var isLiked: Boolean = false
    ) : FestivalItem()

    data class Artist(
        val name: String,
        val genre: String,
        val stage: String,
        val time: String,
        @DrawableRes val imageRes: Int,
        var isLiked: Boolean = false
    ) : FestivalItem()
}
