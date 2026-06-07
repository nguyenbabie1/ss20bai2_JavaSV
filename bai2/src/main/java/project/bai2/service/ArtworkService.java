package project.bai2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import project.bai2.Repository.AccountRepository;
import project.bai2.Repository.ArtworkRepository;
import project.bai2.dto.ArtworkDTO;
import project.bai2.entity.Account;
import project.bai2.entity.Artwork;


import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final AccountRepository accountRepository;

    public List<ArtworkDTO> getArtworks() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        Account account =
                accountRepository
                        .findByUsername(username)
                        .orElseThrow();

        List<String> roles =
                authentication
                        .getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList();

        List<Artwork> artworks =
                artworkRepository.findAll();

        if(roles.contains("ROLE_ADMIN")){

            return artworks.stream()
                    .map(this::toDTO)
                    .toList();
        }

        return artworks.stream()
                .filter(artwork ->

                        artwork.getIsPublished()

                                ||

                                artwork.getOwner()
                                        .getId()
                                        .equals(account.getId())
                )
                .map(this::toDTO)
                .toList();
    }

    private ArtworkDTO toDTO(
            Artwork artwork
    ){

        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .isPublished(artwork.getIsPublished())
                .ownerUsername(
                        artwork.getOwner()
                                .getUsername()
                )
                .build();
    }
}
