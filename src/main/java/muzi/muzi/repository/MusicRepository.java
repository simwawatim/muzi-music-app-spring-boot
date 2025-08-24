package muzi.muzi.repository;

import muzi.muzi.models.Music;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MusicRepository extends JpaRepository<Music, Long> {
    List<Music> findByTitleContainingIgnoreCase(String title);

    // Search by artist containing keyword (case-insensitive)
    List<Music> findByArtistContainingIgnoreCase(String artist);

    // Optional: search by title or artist
    List<Music> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(String title, String artist);
}
