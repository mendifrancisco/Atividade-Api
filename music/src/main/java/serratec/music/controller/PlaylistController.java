package serratec.music.controller;

import java.net.URI;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import serratec.music.entity.Musica;
import serratec.music.entity.Playlist;
import serratec.music.entity.Usuario;
import serratec.music.exception.UsuarioException;
import serratec.music.repository.MusicaRepository;
import serratec.music.repository.PlaylistRepository;
import serratec.music.repository.UsuarioRepository;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {

    private final PlaylistRepository playlistRepository;
    private final UsuarioRepository usuarioRepository;
    private final MusicaRepository musicaRepository;

    public PlaylistController(PlaylistRepository playlistRepository, UsuarioRepository usuarioRepository, MusicaRepository musicaRepository) {
        this.playlistRepository = playlistRepository;
        this.usuarioRepository = usuarioRepository;
        this.musicaRepository = musicaRepository;
    }

    @Operation(summary = "Listar playlists")
    @GetMapping
    public List<Playlist> listAll() { return playlistRepository.findAll(); }

    @Operation(summary = "Buscar playlist por id")
    @GetMapping("/{id}")
    public Playlist getById(@PathVariable Long id) { return playlistRepository.findById(id).orElseThrow(() -> new UsuarioException("Playlist não encontrada: " + id)); }

    public static class PlaylistCreateRequest {
        @NotBlank
        public String nome;
        public String descricao;
        public Long usuarioId;
        public List<Long> musicaIds;
    }

    @Operation(summary = "Criar playlist e associar a usuário existente")
    @PostMapping
    public ResponseEntity<Playlist> create(@Valid @RequestBody PlaylistCreateRequest req) {
        Usuario u = usuarioRepository.findById(req.usuarioId).orElseThrow(() -> new UsuarioException("Usuário não encontrado: " + req.usuarioId));

        Playlist p = new Playlist();
        p.setNome(req.nome);
        p.setDescricao(req.descricao);
        p.setUsuario(u);

        if (req.musicaIds != null && !req.musicaIds.isEmpty()) {
            Set<Musica> musicas = req.musicaIds.stream()
                    .map(id -> musicaRepository.findById(id).orElseThrow(() -> new UsuarioException("Música não encontrada: " + id)))
                    .collect(Collectors.toSet());
            p.setMusicas(musicas);
        }

        Playlist saved = playlistRepository.save(p);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(uri).body(saved);
    }

    public static class PlaylistUpdateRequest {
        public String nome;
        public String descricao;
        public List<Long> musicaIds;
    }

    @Operation(summary = "Atualizar playlist — permite alterar lista de músicas")
    @PutMapping("/{id}")
    public Playlist update(@PathVariable Long id, @Valid @RequestBody PlaylistUpdateRequest req) {
        Playlist p = playlistRepository.findById(id).orElseThrow(() -> new UsuarioException("Playlist não encontrada: " + id));
        if (req.nome != null) p.setNome(req.nome);
        if (req.descricao != null) p.setDescricao(req.descricao);
        if (req.musicaIds != null) {
            Set<Musica> musicas = req.musicaIds.stream()
                    .map(mId -> musicaRepository.findById(mId).orElseThrow(() -> new UsuarioException("Música não encontrada: " + mId)))
                    .collect(Collectors.toSet());
            p.setMusicas(musicas);
        }
        return playlistRepository.save(p);
    }

    @Operation(summary = "Deletar playlist")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Playlist p = playlistRepository.findById(id).orElseThrow(() -> new UsuarioException("Playlist não encontrada: " + id));
        playlistRepository.delete(p);
        return ResponseEntity.noContent().build();
    }
}
