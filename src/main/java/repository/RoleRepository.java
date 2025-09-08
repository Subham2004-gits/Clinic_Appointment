package repository;

import entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    // find role by its name (e.g. ROLE_ADMIN, ROLE_DOCTOR, ROLE_PATIENT)
    Optional<Role> findByName(String name);
}
