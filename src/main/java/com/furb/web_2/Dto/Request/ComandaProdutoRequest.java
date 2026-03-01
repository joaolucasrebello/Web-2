package com.furb.web_2.Dto.Request;

import java.math.BigDecimal;

public record ComandaProdutoRequest(
        Long id,
        String nome,
        BigDecimal preco
) {}
