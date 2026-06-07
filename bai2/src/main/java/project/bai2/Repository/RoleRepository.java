package project.bai2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai2.entity.Role;

public interface RoleRepository
        extends JpaRepository<Role, Long> {
}
