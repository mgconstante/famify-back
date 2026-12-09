
package br.edu.unifio.famify.controllers;

import br.edu.unifio.famify.services.ListaDeDesejosService;
import br.edu.unifio.famify.security.UsuarioDetails;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/listas-de-desejos")
public class ListaDeDesejosController {

    private final ListaDeDesejosService listaDeDesejosService;

    public ListaDeDesejosController(
            ListaDeDesejosService listaDeDesejosService) {

        this.listaDeDesejosService = listaDeDesejosService;
    }

    @PostMapping("/jogos/{jogoId}")
    public ResponseEntity<String> adicionarJogo(
            @PathVariable Integer jogoId,
            @AuthenticationPrincipal UsuarioDetails usuario) {

        listaDeDesejosService.adicionarJogo(
                usuario.getId(),
                jogoId
        );

        return ResponseEntity.ok(
                "Jogo adicionado à lista de desejos com sucesso!"
        );
    }

    @DeleteMapping("/jogos/{jogoId}")
    public ResponseEntity<Void> removerJogo(
            @PathVariable Integer jogoId,
            @AuthenticationPrincipal UsuarioDetails usuario) {

        listaDeDesejosService.removerJogo(
                usuario.getId(),
                jogoId
        );

        return ResponseEntity.noContent().build();
    }
}
