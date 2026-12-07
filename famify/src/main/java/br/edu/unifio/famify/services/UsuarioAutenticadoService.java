
package br.edu.unifio.famify.services;

import br.edu.unifio.famify.entidades.Usuario;
import br.edu.unifio.famify.repositorios.UsuarioRepositorio;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioAutenticadoService {

    private final UsuarioRepositorio usuarioRepositorio;

    public UsuarioAutenticadoService(
            UsuarioRepositorio usuarioRepositorio) {

        this.usuarioRepositorio = usuarioRepositorio;
    }

    public Usuario buscarUsuario(Authentication authentication) {

        return usuarioRepositorio
                .findByNome(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Usuário autenticado não encontrado"
                ));
    }

    public Integer buscarId(Authentication authentication) {

        return buscarUsuario(authentication).getId();
    }
}
