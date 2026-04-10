package com.twtechonlogies.lddm_atv1.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Exercicio(
    val id : Int,
    @SerialName("objective")
    val objectiveId : Int,
    val exercicio: String,

    val duracao : Float,
    val qntRepeticoes: Int,
)
