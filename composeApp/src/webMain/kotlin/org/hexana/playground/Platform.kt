package org.hexana.playground

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform