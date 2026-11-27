package br.edu.unifio.famify.repositorios;
import org.springframework.data.jpa.repository.JpaRepository;


import br.edu.unifio.famify.entidades.FamiliaMembros;
import br.edu.unifio.famify.entidades.Usuario;

public interface FamiliaMembrosRepositorio extends JpaRepository<FamiliaMembros,Integer> {
    boolean existsByUsuario(Usuario usuario);
}
