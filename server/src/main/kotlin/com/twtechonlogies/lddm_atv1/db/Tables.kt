package com.twtechonlogies.lddm_atv1.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption

object Users : IntIdTable("users") {
    val nome = text("nome")
    val email = text("email")
    val objectiveId =  reference("objective_id", Users, onDelete = ReferenceOption.CASCADE)
    val imc = float("imc")

}

object Objetivos : IntIdTable("objetivos") {
    val objetivo = text("objetivo")

}

object Exercicios : IntIdTable("exercicios") {
    val objectiveID = reference("objective_id", Users, onDelete = ReferenceOption.CASCADE)
    val exercicio = text("exercicio")
    val duracao = float("duracao")
    val qntRepeticoes = integer("qnt_repeticoes")
}