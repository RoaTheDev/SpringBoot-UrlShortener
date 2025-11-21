package io.roa.urlshortener.DTO.response;

import java.util.Set;

public record UserAuthResponse (
    String email,
    String password,
    Set<String> permissions
){}