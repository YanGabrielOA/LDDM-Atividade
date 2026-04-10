package com.twtechonlogies.lddm_atv1.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class User(
    val id: Int,
    val nome: String,
    val email: String,
    @SerialName("objectiveId")
    val objectiveId : Int,

    val imc: Float,


    )