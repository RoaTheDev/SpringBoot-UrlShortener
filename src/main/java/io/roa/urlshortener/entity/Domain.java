package io.roa.urlshortener.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "domains", indexes = {@Index(name = "idx_user_id", columnList = "user_id"), @Index(name = "idx_domain_name", columnList = "domain_name"), @Index(name = "idx_is_active", columnList = "is_active")})
@FieldNameConstants
@EntityListeners(AuditingEntityListener.class)
public class Domain extends BaseEntity {

    @Column(name = "domain_name", unique = true, nullable = false)
    private String domainName;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = false;

    @Column(name = "is_default")
    private boolean isDefault = false;

    @Column(name = "verified_at")
    private Date verifiedAt;

    @OneToMany(mappedBy = Url.Fields.domain, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Url> urls;

    @Setter(AccessLevel.NONE)
    @Column(name = "user_id", insertable = false, updatable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private Users user;
}