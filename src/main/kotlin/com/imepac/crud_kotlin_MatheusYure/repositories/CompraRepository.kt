package com.imepac.crud_kotlin_MatheusYure.repositories

import com.imepac.crud_kotlin_MatheusYure.Entity.Compra
import com.imepac.crud_kotlin_MatheusYure.Entity.Usuario
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface CompraRepository : JpaRepository<Compra, Long> {
    @Query("SELECT DISTINCT pc.pedido.usuario FROM PedidoCompra pc WHERE pc.fornecedor.id = :fornecedorId")
    fun findUsuariosByFornecedorId(fornecedorId: Long): List<Usuario>
}
