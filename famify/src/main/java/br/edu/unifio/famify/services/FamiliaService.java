package br.edu.unifio.famify.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.edu.unifio.famify.entidades.BibliotecaJogo;
import br.edu.unifio.famify.entidades.Familia;
import br.edu.unifio.famify.entidades.FamiliaMembros;
import br.edu.unifio.famify.entidades.Usuario;
import br.edu.unifio.famify.exceptions.UsuarioComFamiliaException;
import br.edu.unifio.famify.exceptions.UsuarioNaoDonoException;
import br.edu.unifio.famify.repositorios.BibliotecaJogoRepositorio;
import br.edu.unifio.famify.repositorios.BibliotecaRepositorio;
import br.edu.unifio.famify.repositorios.FamiliaMembrosRepositorio;
import br.edu.unifio.famify.repositorios.FamiliaRepositorio;
import br.edu.unifio.famify.repositorios.UsuarioRepositorio;
import jakarta.transaction.Transactional;

@Service
public class FamiliaService {
    private final FamiliaMembrosRepositorio familiaMembrosRepositorio;
    private final FamiliaRepositorio familiaRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    private final BibliotecaRepositorio bibliotecaRepositorio;
    private final BibliotecaJogoRepositorio bibliotecaJogoRepositorio;

    public FamiliaService(
            FamiliaRepositorio familiaRepositorio,
            FamiliaMembrosRepositorio familiaMembrosRepositorio,
            UsuarioRepositorio usuarioRepositorio,
            BibliotecaRepositorio bibliotecaRepositorio,
            BibliotecaJogoRepositorio bibliotecaJogoRepositorio) {
        this.familiaRepositorio = familiaRepositorio;
        this.familiaMembrosRepositorio = familiaMembrosRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.bibliotecaRepositorio = bibliotecaRepositorio;
        this.bibliotecaJogoRepositorio = bibliotecaJogoRepositorio;
    }

    @Transactional
    public Familia criarFamilia(Usuario usuario, String nomeFamilia) {
        if (familiaMembrosRepositorio.existsByUsuario(usuario)) {
            throw new UsuarioComFamiliaException("Usuário já pertence a uma familia!");
        }
        Familia familia = new Familia();
        familia.setUsuario(usuario);
        familia.setNomeFamilia(nomeFamilia);
        Familia familiaSalva = familiaRepositorio.save(familia);

        FamiliaMembros membro = new FamiliaMembros();
        membro.setFamilia(familia);
        membro.setUsuario(usuario);

        familiaMembrosRepositorio.save(membro);
        return familiaSalva;
    }

    @Transactional
    public void adicionarMembro(Integer usuarioId, Integer familiaId, Integer solicitanteId) {
        Familia familia = familiaRepositorio.findById(familiaId)
                .orElseThrow(() -> new IllegalArgumentException("Familia não encontrada"));

        if (!familia.getUsuario().getId().equals(solicitanteId)) {
            throw new UsuarioNaoDonoException("Usuario sem permissão");
        }

        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        if (familiaMembrosRepositorio.existsByUsuario(usuario)) {
            throw new UsuarioComFamiliaException("Usuário já pertence a uma familia!");
        }

        if (familiaMembrosRepositorio.countByFamilia(familia) >= 6) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A família já possui 6 integrantes!");
        }

        FamiliaMembros membro = new FamiliaMembros();
        membro.setUsuario(usuario);
        membro.setFamilia(familia);
        familiaMembrosRepositorio.save(membro);

    }

    @Transactional
    public Set<Integer> buscarJogosFamilia(Familia familia) {
        Set<Integer> jogos = new HashSet<>();
        List<FamiliaMembros> membros = familiaMembrosRepositorio.findByFamilia(familia);

        for (FamiliaMembros membro : membros) {
            Usuario usuario = membro.getUsuario();
            bibliotecaRepositorio.findByUsuario(usuario).ifPresent(biblioteca -> {
                List<BibliotecaJogo> jogosBiblioteca = bibliotecaJogoRepositorio.findByBiblioteca(biblioteca);

                for (BibliotecaJogo jogo : jogosBiblioteca) {
                    jogos.add(jogo.getJogo().getId());
                }
            });
        }

        return jogos;
    }

    @Transactional
    public void removerMembro(
            Integer familiaId,
            Integer usuarioId,
            Integer solicitanteId) {

        Familia familia = familiaRepositorio.findById(familiaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Família não encontrada"));

        if (!familia.getUsuario().getId().equals(solicitanteId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Apenas o dono da família pode remover membros");
        }

        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado"));

        if (familia.getUsuario().getId().equals(usuarioId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "O dono da família não pode ser removido");
        }

        FamiliaMembros membro = familiaMembrosRepositorio
                .findByFamiliaAndUsuario(familia, usuario)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "O usuário não pertence a esta família"));

        familiaMembrosRepositorio.delete(membro);
    }

}
