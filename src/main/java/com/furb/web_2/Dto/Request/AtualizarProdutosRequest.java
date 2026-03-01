package com.furb.web_2.Dto.Request;

import java.util.List;

public record AtualizarProdutosRequest(
        List<ComandaProdutoRequest> produtos
) {}
