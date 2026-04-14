package com.personal.portfolio.portfolio

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello Mr Singh, ${platform.name}!"
    }
}