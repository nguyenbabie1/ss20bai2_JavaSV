package project.bai2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.bai2.Repository.AccountRepository;
import project.bai2.Repository.TokenSessionRepository;
import project.bai2.dto.AuthResponse;
import project.bai2.dto.LoginRequest;
import project.bai2.dto.RefreshRequest;
import project.bai2.entity.Account;
import project.bai2.entity.TokenSession;


import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final AccountRepository accountRepository;
    private final TokenSessionRepository tokenRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Account account = accountRepository
                .findByUsername(request.getUsername())
                .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(account);

        String refreshToken =
                jwtService.generateRefreshToken(account);

        TokenSession session = TokenSession.builder()
                .refreshTokenValue(refreshToken)
                .expired(false)
                .revoked(false)
                .account(account)
                .build();

        tokenRepository.save(session);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Transactional
    public AuthResponse refreshToken(
            RefreshRequest request
    ) {

        TokenSession session =
                tokenRepository
                        .findByRefreshTokenValue(
                                request.getRefreshToken()
                        )
                        .orElseThrow();

        if(session.getExpired() || session.getRevoked()){
            throw new RuntimeException("Refresh token invalid");
        }

        String accessToken =
                jwtService.generateAccessToken(
                        session.getAccount()
                );

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(request.getRefreshToken())
                .build();
    }

    @Transactional
    public void logout(Long accountId){

        List<TokenSession> sessions =
                tokenRepository
                        .findByAccountIdAndRevokedFalseAndExpiredFalse(
                                accountId
                        );

        sessions.stream()
                .forEach(session -> {
                    session.setExpired(true);
                    session.setRevoked(true);
                });

        tokenRepository.saveAll(sessions);

        SecurityContextHolder.clearContext();
    }
}
