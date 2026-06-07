package project.bai2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import project.bai2.dto.AuthResponse;
import project.bai2.dto.LoginRequest;
import project.bai2.dto.RefreshRequest;
import project.bai2.entity.Account;
import project.bai2.service.AuthenticationService;

@RestController
@RequestMapping("/api/gallery/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ) {

        return authenticationService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(
            @RequestBody RefreshRequest request
    ) {

        return authenticationService.refreshToken(request);
    }

    @PostMapping("/logout")
    public String logout(
            Authentication authentication
    ) {

        Account account =
                (Account) authentication.getPrincipal();

        authenticationService.logout(
                account.getId()
        );

        return "Logout success";
    }
}
