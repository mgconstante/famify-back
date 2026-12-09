
package br.edu.unifio.famify.controllers;

import br.edu.unifio.famify.dto.CadastroFamiliaDTO;
import br.edu.unifio.famify.dto.FamiliaDTO;
import br.edu.unifio.famify.entidades.Familia;
import br.edu.unifio.famify.entidades.Usuario;
import br.edu.unifio.famify.services.FamiliaService;
import br.edu.unifio.famify.repositorios.UsuarioRepositorio;
import br.edu.unifio.famify.security.UsuarioDetails;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/familias")
public class FamiliaController {

        private final FamiliaService familiaService;
        private final UsuarioRepositorio usuarioRepositorio;

        public FamiliaController(
                        FamiliaService familiaService,
                        UsuarioRepositorio usuarioRepositorio) {

                this.familiaService = familiaService;
                this.usuarioRepositorio = usuarioRepositorio;
        }

        @PostMapping("/criar")
        public ResponseEntity<FamiliaDTO> criarFamilia(
                        @RequestBody CadastroFamiliaDTO dados,
                        @AuthenticationPrincipal UsuarioDetails usuarioDetails
                        ) {

                Usuario usuario = usuarioRepositorio
                                .findById(usuarioDetails.getId())
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "Usuário não encontrado"));

                Familia familia = familiaService.criarFamilia(
                                usuario,
                                dados.nomeFamilia());

                FamiliaDTO resposta = new FamiliaDTO(
                                familia.getId(),
                                familia.getNomeFamilia(),
                                familia.getUsuario().getId());

                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(resposta);
        }

        @PostMapping("/{familiaId}/membros/{usuarioId}")
        public ResponseEntity<String> adcionarMembro(
                        @PathVariable Integer usuarioId,
                        @PathVariable Integer familiaId,
                        @AuthenticationPrincipal UsuarioDetails solicitante) {
                familiaService.adicionarMembro(usuarioId, familiaId,solicitante.getId());
                return ResponseEntity.ok(
                                "Usuario adicionado à familia steam com sucesso!");

        }

        @DeleteMapping("/{familiaId}/membros/{usuarioId}")
        public ResponseEntity<Void> removerMembro(
                        @PathVariable Integer familiaId,
                        @PathVariable Integer usuarioId,
                        @AuthenticationPrincipal UsuarioDetails usuario) {

                familiaService.removerMembro(
                                familiaId,
                                usuarioId,
                                usuario.getId());

                return ResponseEntity.noContent().build();
        }

}
