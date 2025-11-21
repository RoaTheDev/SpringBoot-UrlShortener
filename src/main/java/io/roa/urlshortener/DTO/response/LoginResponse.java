package io.roa.urlshortener.DTO.response;

import java.util.List;

public record LoginResponse(String userId, List<String> permissions) {
}
