package io.roa.urlshortener.config.seeder;

import io.roa.urlshortener.entity.Permission;
import io.roa.urlshortener.repo.PermissionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
class PermissionSeeder implements CommandLineRunner {
    private final PermissionRepo permissionRepo;

    @Override
    public void run(String... args) {
        List.of(
                "URL_CREATE", "URL_READ_OWN", "URL_UPDATE_OWN", "URL_DELETE_OWN",
                "URL_READ_ANY", "URL_DELETE_ANY",
                "DOMAIN_CREATE", "DOMAIN_MANAGE_OWN", "DOMAIN_MANAGE_ANY",
                "ADMIN_PANEL_ACCESS"
        ).forEach(name -> {
            if (!permissionRepo.existsByName(name)) {
                permissionRepo.save(Permission.builder().name(name).build());
            }
        });
    }
}