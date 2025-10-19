package serratec.music.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import serratec.music.entity.Playlist;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {}
