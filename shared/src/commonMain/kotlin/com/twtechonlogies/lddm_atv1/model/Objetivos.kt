package com.twtechonlogies.lddm_atv1.model

import kotlinx.serialization.Serializable

@Serializable
data class Objetivo (
    val id : Int,
    val objetivo : String,

)