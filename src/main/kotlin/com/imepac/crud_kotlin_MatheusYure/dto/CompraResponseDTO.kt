package com.imepac.crud_kotlin_MatheusYure.dto

data class CompraResponseDTO(
    val id: Long,
    val descricao: String,
    val itens: List<ItemAprovadoInfo>
)