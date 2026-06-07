package project.bai2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai2.entity.Account;

import java.util.Optional;

public interface AccountRepository
        extends JpaRepository<Account, Long> {

    Optional<Account> findByUsername(String username);
}
