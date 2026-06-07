package project.bai2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.bai2.dto.ArtworkDTO;
import project.bai2.service.ArtworkService;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public List<ArtworkDTO> getAllArtworks() {

        return artworkService.getArtworks();
    }
}
