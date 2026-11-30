
package br.edu.unifio.famify.services;

import br.edu.unifio.famify.entidades.Usuario;
import br.edu.unifio.famify.repositorios.UsuarioRepositorio;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepositorio usuarioRepositorio;

    public UsuarioDetailsService(
            UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
public UserDetails loadUserByUsername(String nome) {

    System.out.println("Buscando usuario: " + nome);

    Usuario usuario = usuarioRepositorio.findByNome(nome)
            .orElseThrow(() -> new UsernameNotFoundException(
                    "Usuário não encontrado"
            ));

    System.out.println("Usuario encontrado: " + usuario.getNome());
    System.out.println("Perfil: " + usuario.getPerfil());

    return User.builder()
            .username(usuario.getNome())
            .password(usuario.getSenha())
            .roles(usuario.getPerfil().name())
            .build();
}
}
