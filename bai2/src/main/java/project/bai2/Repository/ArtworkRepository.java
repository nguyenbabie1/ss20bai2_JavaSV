package project.bai2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai2.entity.Artwork;

public interface ArtworkRepository
        extends JpaRepository<Artwork, Long> {
}
