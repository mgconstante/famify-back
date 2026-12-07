package br.edu.unifio.famify.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.unifio.famify.entidades.Familia;
import br.edu.unifio.famify.entidades.FamiliaMembros;
import br.edu.unifio.famify.entidades.Usuario;

public interface FamiliaMembrosRepositorio
        extends JpaRepository<FamiliaMembros, Integer> {

    boolean existsByUsuario(Usuario usuario);

    Optional<FamiliaMembros> findByUsuario(Usuario usuario);

    List<FamiliaMembros> findByFamilia(Familia familia);

    Optional<FamiliaMembros> findByFamiliaAndUsuario(
        Familia familia,
        Usuario usuario
    );

    long countByFamilia(Familia familia);
}