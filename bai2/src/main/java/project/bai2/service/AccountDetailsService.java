package project.bai2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import project.bai2.Repository.AccountRepository;
import project.bai2.entity.Account;

@Service
@RequiredArgsConstructor
public class AccountDetailsService
        implements UserDetailsService {

    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(
            String username
    ) throws UsernameNotFoundException {

        Account account = accountRepository
                .findByUsername(username)
                .orElseThrow(
                        () -> new UsernameNotFoundException("Not found")
                );

        return new User(
                account.getUsername(),
                account.getPassword(),
                account.getRoles()
                        .stream()
                        .map(role ->
                                new SimpleGrantedAuthority(
                                        role.getRoleName()
                                )
                        )
                        .toList()
        );
    }
}
