package com.shinobi.auth_service.dto.response;

import java.util.List;

public record LoginResponse(

        String accessToken,

        String tokenType,

        long expiresIn,

        List<String> scopes,

        String refreshToken,

        long refreshTokenExpiresIn

) {}