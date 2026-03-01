package com.furb.web_2.Dto.Request;

import java.util.List;

public record ComandaRequest(
        Long idCliente,
        String nomeCliente,
        String telefoneCliente,
        List<ComandaProdutoRequest> produtos
) {}
