package com.furb.web_2.Repository;

import com.furb.web_2.Entidades.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoDAO extends JpaRepository<Produto,Long> {
}
