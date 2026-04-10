package com.twtechonlogies.lddm_atv1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
expect fun serverHost(): String