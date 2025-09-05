package com.imepac.crud_kotlin_MatheusYure.dto

data class ItemAprovadoInfo(
    val pedidoCompraId: Long,
    val usuarioId: Long,
    val fornecedorId: Long,
    val status: String
)