package serratec.music.entity;

	import java.util.HashSet;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

	@Entity
	@Table(name = "playlist")
	public class Playlist {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank
	    @Schema(description = "Nome da playlist")
	    private String nome;
	    
	    @Schema(description = "Descrição da playlist")
	    private String descricao;

	    @ManyToMany
	    @JoinTable(name = "playlist_musica",
	        joinColumns = @JoinColumn(name = "playlist_id"),
	        inverseJoinColumns = @JoinColumn(name = "musica_id"))
	    private Set<Musica> musicas = new HashSet<>();

	    @ManyToOne
	    @JoinColumn(name = "usuario_id")
	    private Usuario usuario;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public Set<Musica> getMusicas() {
			return musicas;
		}

		public void setMusicas(Set<Musica> musicas) {
			this.musicas = musicas;
		}

		public Usuario getUsuario() {
			return usuario;
		}

		public void setUsuario(Usuario usuario) {
			this.usuario = usuario;
		}
	
	    
	}