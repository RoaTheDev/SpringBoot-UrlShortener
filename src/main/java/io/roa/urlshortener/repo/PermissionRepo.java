package io.roa.urlshortener.repo;

import io.roa.urlshortener.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepo extends JpaRepository<Permission, Long> {
    boolean existsByName(String name);
}
