package muzi.muzi.controller;

import muzi.muzi.models.Music;
import muzi.muzi.repository.MusicRepository;
import muzi.muzi.service.MusicService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/music")
public class MusicController {

    private final MusicService musicService;
    private final MusicRepository musicRepository;

    public MusicController(MusicService musicService, MusicRepository musicRepository) {
        this.musicService = musicService;
        this.musicRepository = musicRepository;
    }

    @PostMapping("/upload")
    public Music uploadMusic(@RequestParam("file") MultipartFile file,
                             @RequestParam("title") String title,
                             @RequestParam("artist") String artist) throws IOException {
        return musicService.uploadMusic(file, title, artist);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadMusic(@PathVariable Long id) throws IOException {
        Music music = musicRepository.findById(id).orElseThrow();
        Path path = Paths.get("uploads").resolve(music.getFileName());
        byte[] data = Files.readAllBytes(path);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + music.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);
    }

    @GetMapping
    public ResponseEntity<?> listAllMusic() {
        return ResponseEntity.ok(musicRepository.findAll());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchMusic(@RequestParam("query") String query) {
        return ResponseEntity.ok(musicRepository.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(query, query));
    }
}
