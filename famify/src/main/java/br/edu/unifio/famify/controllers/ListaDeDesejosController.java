
package br.edu.unifio.famify.controllers;

import br.edu.unifio.famify.services.ListaDeDesejosService;
import br.edu.unifio.famify.services.UsuarioAutenticadoService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/listas-de-desejos")
public class ListaDeDesejosController {

    private final ListaDeDesejosService listaDeDesejosService;
    private final UsuarioAutenticadoService usuarioAutenticadoService;

    public ListaDeDesejosController(
            ListaDeDesejosService listaDeDesejosService,
            UsuarioAutenticadoService usuarioAutenticadoService) {

        this.listaDeDesejosService = listaDeDesejosService;
        this.usuarioAutenticadoService = usuarioAutenticadoService;
    }

    @PostMapping("/jogos/{jogoId}")
    public ResponseEntity<String> adicionarJogo(
            @PathVariable Integer jogoId,
            Authentication authentication) {

        Integer usuarioId =
                usuarioAutenticadoService.buscarId(authentication);

        listaDeDesejosService.adicionarJogo(usuarioId, jogoId);

        return ResponseEntity.ok(
                "Jogo adicionado à lista de desejos com sucesso!"
        );
    }

    @DeleteMapping("/jogos/{jogoId}")
    public ResponseEntity<Void> removerJogo(
            @PathVariable Integer jogoId,
            Authentication authentication) {

        Integer usuarioId =
                usuarioAutenticadoService.buscarId(authentication);

        listaDeDesejosService.removerJogo(usuarioId, jogoId);

        return ResponseEntity.noContent().build();
    }
}
