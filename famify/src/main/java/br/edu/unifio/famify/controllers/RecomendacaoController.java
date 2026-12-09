
package br.edu.unifio.famify.controllers;

import br.edu.unifio.famify.dto.RecomendacaoDTO;
import br.edu.unifio.famify.security.UsuarioDetails;
import br.edu.unifio.famify.services.RecomendacaoService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class RecomendacaoController {

    private final RecomendacaoService recomendacaoService;

    public RecomendacaoController(
            RecomendacaoService recomendacaoService) {

        this.recomendacaoService = recomendacaoService;
    }

    @GetMapping("/recomendacoes")
    public ResponseEntity<List<RecomendacaoDTO>> recomendar(
        @AuthenticationPrincipal UsuarioDetails usuario) {

        List<RecomendacaoDTO> recomendacoes =
                recomendacaoService.recomendar(usuario.getId());

        return ResponseEntity.ok(recomendacoes);
    }
}
