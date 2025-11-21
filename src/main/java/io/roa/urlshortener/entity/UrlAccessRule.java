package io.roa.urlshortener.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@FieldNameConstants
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "url_access_rules")
public class UrlAccessRule extends BaseEntity {

    @Column(name = "max_clicks")
    private Long maxClicks;

    @Setter(AccessLevel.NONE)
    @Column(name = "url_id", insertable = false, updatable = false)
    private Long urlId;
    @OneToOne
    @JoinColumn(name = "url_id", unique = true, foreignKey = @ForeignKey(name = "fk_accessRule_url"))
    private Url url;
}
