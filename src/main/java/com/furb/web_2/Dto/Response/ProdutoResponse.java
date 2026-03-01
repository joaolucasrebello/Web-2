package com.furb.web_2.Dto.Response;

import java.math.BigDecimal;

public record ProdutoResponse(
        long id,
        String nome,
        BigDecimal preco
) {
}
