
package co.za.portfolio.repository;

import co.za.portfolio.domain.Users;
import co.za.portfolio.domain.UsersRoles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsersRepository extends JpaRepository<Users, UUID> {

    boolean existsByEmail(String email);

    Optional<Users> findByEmail(String email);

    List<Users> findByUserRoles(UsersRoles userRoles);
}