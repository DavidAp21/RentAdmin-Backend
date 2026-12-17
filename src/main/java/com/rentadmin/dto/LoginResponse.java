package com.rentadmin.dto;

public record LoginResponse(
        String token,
        String tipo,
        String username,
        String nombres,
        String rol,
        long expiraEn
) {}