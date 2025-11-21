package io.roa.urlshortener.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@FieldNameConstants
@EntityListeners(AuditingEntityListener.class)
@Table(name = "link_previews")
public class LinkPreview extends BaseEntity {

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "title")
    private String title;

    @Column(name = "description", length = 500)
    private String description;

    @Setter(AccessLevel.NONE)
    @Column(name = "url_id", insertable = false, updatable = false)
    private Long urlId;

    @OneToOne
    @JoinColumn(name = "url_id", unique = true, foreignKey = @ForeignKey(name = "fk_linkPreview_url"))
    private Url url;

}
