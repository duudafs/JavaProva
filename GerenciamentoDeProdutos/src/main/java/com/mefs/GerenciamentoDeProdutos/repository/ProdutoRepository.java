package com.mefs.GerenciamentoDeProdutos.repository;

import com.mefs.GerenciamentoDeProdutos.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {
}
