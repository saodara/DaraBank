package com.dara.mobilebankingapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform