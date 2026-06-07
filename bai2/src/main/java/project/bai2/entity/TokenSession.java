package project.bai2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "token_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1000)
    private String refreshTokenValue;

    private Boolean revoked;

    private Boolean expired;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
}
