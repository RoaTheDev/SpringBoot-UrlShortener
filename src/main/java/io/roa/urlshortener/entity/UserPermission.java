package io.roa.urlshortener.entity;

import io.roa.urlshortener.entity.value.UserPermissionPK;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.experimental.FieldNameConstants;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@FieldNameConstants
@Table(name = "user_permissions")
public class UserPermission {
    @EmbeddedId
    private UserPermissionPK id;

    @MapsId(UserPermissionPK.Fields.userId)
    @ManyToOne(fetch = LAZY)
    private Users user;

    @MapsId(UserPermissionPK.Fields.permissionId)
    @ManyToOne(fetch = LAZY)
    private Permission permission;
}