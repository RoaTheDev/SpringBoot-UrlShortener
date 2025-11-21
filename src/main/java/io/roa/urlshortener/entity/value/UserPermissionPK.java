package io.roa.urlshortener.entity.value;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.experimental.FieldNameConstants;

import java.io.Serializable;

@Embeddable
@FieldNameConstants
public class UserPermissionPK implements Serializable {

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "permission_id")
    private Long permissionId;
}
