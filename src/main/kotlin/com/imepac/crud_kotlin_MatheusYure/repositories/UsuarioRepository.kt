package com.imepac.crud_kotlin_MatheusYure.repositories

import com.imepac.crud_kotlin_MatheusYure.entity.Usuario
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface UsuarioRepository : JpaRepository<Usuario, Long> {
    @Query("SELECT DISTINCT pc.pedido.usuario FROM PedidoCompra pc WHERE pc.fornecedor.id = :fornecedorId")
    fun findUsuariosByFornecedorId(fornecedorId: Long): List<Usuario>
}