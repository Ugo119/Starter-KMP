package com.ugo.starterapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform