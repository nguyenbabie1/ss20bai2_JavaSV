package project.bai2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai2.entity.TokenSession;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository
        extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValue(
            String refreshToken
    );

    List<TokenSession>
    findByAccountIdAndRevokedFalseAndExpiredFalse(
            Long accountId
    );
}
