package io.roa.urlshortener.repo;

import io.roa.urlshortener.DTO.response.UrlActiveSummaryByIdResponse;
import io.roa.urlshortener.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UrlRepo extends JpaRepository<Url, Long>, JpaSpecificationExecutor<Url> {

    @Query("""
            SELECT NEW io.roa.urlshortener.DTO.response.UrlActiveSummaryByIdResponse(u.id,u.shortUrl,u.originalUrl,u.createdAt)
                        FROM Url u
                        WHERE u.user.id = :userId AND u.isActive = true
                               ORDER BY u.createdAt DESC""")
    List<UrlActiveSummaryByIdResponse> findActiveUrlSummaries(@Param("userId") Long userId);


}

