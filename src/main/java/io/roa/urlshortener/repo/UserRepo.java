package io.roa.urlshortener.repo;

import io.roa.urlshortener.DTO.response.UserAuthResponse;
import io.roa.urlshortener.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Users, Long> {
    boolean existsByEmail(String email);

    @Query(value = """
            SELECT NEW io.roa.urlshortener.DTO.response.UserAuthResponse(
                u.email,
                u.password,
                (SELECT CAST(p.name AS string)
                 FROM u.userPermissions up JOIN up.permission p)
            ) FROM Users u WHERE u.email = :email""")
    Optional<UserAuthResponse> findAuthDataByEmail(String email);
}
