package br.edu.unifio.famify.repositorios;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.unifio.famify.entidades.Usuario;
public interface UsuarioRepositorio extends JpaRepository<Usuario,Integer>{

    boolean existsByNome(String nome);

    boolean existsBySteamId(String steamId);

    boolean existsByUsuario(String usuario);

    Optional<Usuario> findByNome(String nome);

    Optional<Usuario> findByUsuario(String usuario);
}
