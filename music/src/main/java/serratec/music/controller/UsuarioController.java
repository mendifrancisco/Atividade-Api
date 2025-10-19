package serratec.music.controller;

import java.net.URI;
import java.util.List;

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
import serratec.music.entity.Usuario;
import serratec.music.exception.UsuarioException;
import serratec.music.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Operation(summary = "Listar todos os usuários")
    @GetMapping
    public List<Usuario> listAll() {
        return usuarioRepository.findAll();
    }

    @Operation(summary = "Buscar usuário por id")
    @GetMapping("/{id}")
    public Usuario getById(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioException("Usuário não encontrado com id: " + id));
    }

    @Operation(summary = "Criar usuário (com perfil aninhado)")
    @PostMapping
    public ResponseEntity<Usuario> create(@Valid @RequestBody Usuario usuario) {
        usuarioRepository.findByEmail(usuario.getEmail()).ifPresent(u -> {
            throw new RuntimeException("Email já cadastrado");
        });

        Usuario saved = usuarioRepository.save(usuario);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(uri).body(saved);
    }

    @Operation(summary = "Atualizar usuário")
    @PutMapping("/{id}")
    public Usuario update(@PathVariable Long id, @Valid @RequestBody Usuario updated) {
        Usuario u = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioException("Usuário não encontrado com id: " + id));
        u.setNome(updated.getNome());
        u.setEmail(updated.getEmail());
        if (updated.getPerfil() != null) {
            u.setPerfil(updated.getPerfil());
        }
        return usuarioRepository.save(u);
    }

    @Operation(summary = "Deletar usuário")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Usuario u = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioException("Usuário não encontrado com id: " + id));
        usuarioRepository.delete(u);
        return ResponseEntity.noContent().build();
    }
}