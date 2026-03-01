package com.furb.web_2.Dto.Request;

public record UsuarioRequest(
        String login,
        String nome,
        String senha,
        String email
) {
}
