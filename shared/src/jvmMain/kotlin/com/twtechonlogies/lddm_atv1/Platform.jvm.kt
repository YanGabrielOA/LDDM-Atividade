package com.twtechonlogies.lddm_atv1

class JVMPlatform : Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()
actual fun serverHost(): String = "localhost"