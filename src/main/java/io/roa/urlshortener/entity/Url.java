package io.roa.urlshortener.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Entity
@FieldNameConstants
@Table(name = "urls", indexes =
        {@Index(name = "IDX_OriginalURL", columnList = "original_url,domain_id", unique = true),
                @Index(name = "IDX_ShortURL", columnList = "short_url,domain_id", unique = true),
                @Index(name = "IDX_DomainID", columnList = "domain_id")})
@EntityListeners(AuditingEntityListener.class)
public class Url extends BaseEntity {
    @Column(name = "short_url", length = 32)
    private String shortUrl;

    @Column(name = "original_url", columnDefinition = "TEXT")
    private String originalUrl;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "expired_at")
    private Date expiredAt;

    @Setter(AccessLevel.NONE)
    @Column(name = "domain_id", insertable = false, updatable = false)
    private Long domainId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "domain_id", foreignKey = @ForeignKey(name = "fk_url_domain"))
    private Domain domain;

    @Setter(AccessLevel.NONE)
    @Column(name = "user_id", insertable = false, updatable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", foreignKey = @ForeignKey(name = "fk_url_user"))
    private Users user;

    @OneToOne(mappedBy = LinkPreview.Fields.url, cascade = CascadeType.ALL)
    private LinkPreview linkPreview;

    @OneToOne(mappedBy = UrlAccessRule.Fields.url, cascade = CascadeType.ALL)
    private UrlAccessRule accessRule;
}
