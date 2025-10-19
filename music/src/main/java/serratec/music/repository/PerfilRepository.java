package serratec.music.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import serratec.music.entity.Perfil;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {}
