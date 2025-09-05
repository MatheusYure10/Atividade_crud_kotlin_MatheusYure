package com.imepac.crud_kotlin_MatheusYure.dto

import com.imepac.crud_kotlin_MatheusYure.Entity.StatusPedidoCompra

data class PedidoCompraDTO(
    val pedidoId: Long,
    val fornecedorId: Long,
    val quantidade: Int
)