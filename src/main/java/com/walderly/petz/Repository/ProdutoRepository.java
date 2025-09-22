package com.walderly.petz.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.walderly.petz.Model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
