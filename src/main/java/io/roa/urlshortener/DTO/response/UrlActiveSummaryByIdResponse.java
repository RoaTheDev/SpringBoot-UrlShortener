package io.roa.urlshortener.DTO.response;

import java.util.Date;

public record UrlActiveSummaryByIdResponse(Long id, String shortUrl, String originalUrl
                                           ,Date createdAt) {
}
