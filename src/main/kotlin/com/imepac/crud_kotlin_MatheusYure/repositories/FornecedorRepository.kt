package com.imepac.crud_kotlin_MatheusYure.repositories

import com.imepac.crud_kotlin_MatheusYure.entity.Fornecedor
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface FornecedorRepository : JpaRepository<Fornecedor, Long>