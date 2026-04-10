package com.twtechonlogies.lddm_atv1

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()
actual fun serverHost(): String = "10.0.2.2"  // Substituir pelo IP do notebook