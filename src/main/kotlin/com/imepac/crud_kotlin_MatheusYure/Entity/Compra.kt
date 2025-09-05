package com.imepac.crud_kotlin_MatheusYure.Entity


import jakarta.persistence.*

@Entity
data class Compra(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var descricao: String,

    @ManyToMany
    @JoinTable(name = "compra_pedidos_compra")
    val pedidosCompra: List<PedidoCompra> = listOf()
)