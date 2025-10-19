package serratec.music.controller;

import java.util.List;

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
import serratec.music.exception.UsuarioException;
import serratec.music.repository.ArtistaRepository;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaRepository artistaRepository;

    public ArtistaController(ArtistaRepository artistaRepository) { 
    	this.artistaRepository = artistaRepository;
    	}

    @Operation(summary = "Listar artistas")
    @GetMapping
    public List<Artista> listAll() { return artistaRepository.findAll(); }

    @Operation(summary = "Buscar artista por id")
    @GetMapping("/{id}")
    public Artista getById(@PathVariable Long id) {
        return artistaRepository.findById(id).orElseThrow(() -> new UsuarioException("Artista não encontrado: " + id));
    }

    @Operation(summary = "Criar artista")
    @PostMapping
    public Artista create(@Valid @RequestBody Artista artista) { return artistaRepository.save(artista); }

    @Operation(summary = "Atualizar artista")
    @PutMapping("/{id}")
    public Artista update(@PathVariable Long id, @Valid @RequestBody Artista updated) {
        Artista a = artistaRepository.findById(id).orElseThrow(() -> new UsuarioException("Artista não encontrado: " + id));
        a.setNome(updated.getNome());
        a.setNacionalidade(updated.getNacionalidade());
        return artistaRepository.save(a);
    }

    @Operation(summary = "Deletar artista")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        Artista a = artistaRepository.findById(id).orElseThrow(() -> new UsuarioException("Artista não encontrado: " + id));
        artistaRepository.delete(a);
    }
}

