package serratec.music.controller;

import java.net.URI;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import serratec.music.entity.Artista;
import serratec.music.entity.Musica;
import serratec.music.exception.UsuarioException;
import serratec.music.repository.ArtistaRepository;
import serratec.music.repository.MusicaRepository;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

    private final MusicaRepository musicaRepository;
    private final ArtistaRepository artistaRepository;

    public MusicaController(MusicaRepository musicaRepository, ArtistaRepository artistaRepository) {
    	this.musicaRepository = musicaRepository;
    	this.artistaRepository = artistaRepository;
    	}

    @Operation(summary = "Listar músicas")
    @GetMapping
    public List<Musica> listAll() { return musicaRepository.findAll(); }

    @Operation(summary = "Buscar música por id")
    @GetMapping("/{id}")
    public Musica getById(@PathVariable Long id) {
        return musicaRepository.findById(id).orElseThrow(() -> new UsuarioException("Música não encontrada: " + id));
    }
 
    @Operation(summary = "Criar música")
    @PostMapping
    public ResponseEntity<Musica> criar(@Valid @RequestBody Musica musica){
   
    Set<Artista> artistasCorretos = new HashSet<>();
    if (musica.getArtistas() != null) {
    for (Artista a : musica.getArtistas()) {
    if (a.getId() != null) {
    Artista encontrado = artistaRepository.findById(a.getId())
    .orElseThrow(() -> new UsuarioException("Artista não encontrado com id " + a.getId()));
    artistasCorretos.add(encontrado);
    }
    }
    }
    musica.setArtistas(artistasCorretos);
    Musica salvo = musicaRepository.save(musica);
    return ResponseEntity.created(URI.create("/musicas/" + salvo.getId())).body(salvo);
    }
    
    
    
    @Operation(summary = "Atualizar música")
    @PutMapping("/{id}")
    public Musica update(@PathVariable Long id, @Valid @RequestBody Musica updated) {
        Musica m = musicaRepository.findById(id).orElseThrow(() -> new UsuarioException("Música não encontrada: " + id));
        m.setTitulo(updated.getTitulo());
        m.setMinutos(updated.getMinutos());
        m.setGenero(updated.getGenero());
        return musicaRepository.save(m);
    }

    @Operation(summary = "Deletar música")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        Musica m = musicaRepository.findById(id).orElseThrow(() -> new UsuarioException("Música não encontrada: " + id));
        musicaRepository.delete(m);
    }
}

