package com.furb.web_2.Dto.Response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.furb.web_2.Dto.Request.ComandaProdutoRequest;
import java.util.List;

public record ComandaResponse(
        Long idCliente,
        String nomeCliente,
        String telefoneCliente,
        List<ComandaProdutoRequest> produtos
) {
}
