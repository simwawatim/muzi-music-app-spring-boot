package muzi.muzi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import muzi.muzi.models.Music;
import muzi.muzi.repository.MusicRepository;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;

@Service
public class MusicService {

    @Value("${music.upload-dir}")
    private String uploadDir;

    private final MusicRepository musicRepository;

    public MusicService(MusicRepository musicRepository) {
        this.musicRepository = musicRepository;
    }

    public Music uploadMusic(MultipartFile file, String title, String artist) throws IOException {
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        Music music = Music.builder()
                .title(title)
                .artist(artist)
                .fileName(fileName)
                .uploadTime(LocalDateTime.now())
                .build();

        return musicRepository.save(music);
    }
}
