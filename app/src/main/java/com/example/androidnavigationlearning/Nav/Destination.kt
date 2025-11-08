package com.example.androidnavigationlearning.Nav

import kotlinx.serialization.Serializable


sealed interface  Destination {
    @Serializable
    object ScreenA : Destination

    @Serializable
    object ScreenB : Destination

    @Serializable
    data class ScreenC(val id: String) : Destination
}