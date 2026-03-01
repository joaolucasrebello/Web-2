package com.furb.web_2.Dto.Response;

public record LoginResponse(
        String access_token,
        String token_type,
        Long expires_in
) {
}
