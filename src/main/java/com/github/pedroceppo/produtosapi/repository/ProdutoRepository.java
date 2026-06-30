package com.github.pedroceppo.produtosapi.repository;

import com.github.pedroceppo.produtosapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, String> {

    public List<Produto> findByNome(String nome);
}
