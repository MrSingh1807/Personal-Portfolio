package com.personal.portfolio.portfolio

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform