package br.edu.unifio.famify.repositorios;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.unifio.famify.entidades.Familia;
import br.edu.unifio.famify.entidades.Usuario;

public interface FamiliaRepositorio extends JpaRepository<Familia,Integer> {
    Optional<Familia> findByUsuario(Usuario usuario);
}
