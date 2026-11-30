
package br.edu.unifio.famify.services;

import br.edu.unifio.famify.dto.RecomendacaoDTO;
import br.edu.unifio.famify.entidades.*;
import br.edu.unifio.famify.repositorios.*;
import br.edu.unifio.famify.enums.TipoRecomendacao;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class RecomendacaoService {

    private final UsuarioRepositorio usuarioRepositorio;
    private final ListaDeDesejosRepositorio listaRepositorio;
    private final ListaDeDesejosJogoRepositorio listaJogoRepositorio;
    private final BibliotecaRepositorio bibliotecaRepositorio;
    private final BibliotecaJogoRepositorio bibliotecaJogoRepositorio;
    private final FamiliaRepositorio familiaRepositorio;
    private final FamiliaMembrosRepositorio familiaMembrosRepositorio;

    public RecomendacaoService(
            UsuarioRepositorio usuarioRepositorio,
            ListaDeDesejosRepositorio listaRepositorio,
            ListaDeDesejosJogoRepositorio listaJogoRepositorio,
            BibliotecaRepositorio bibliotecaRepositorio,
            BibliotecaJogoRepositorio bibliotecaJogoRepositorio,
            FamiliaRepositorio familiaRepositorio,
            FamiliaMembrosRepositorio familiaMembrosRepositorio) {

        this.usuarioRepositorio = usuarioRepositorio;
        this.listaRepositorio = listaRepositorio;
        this.listaJogoRepositorio = listaJogoRepositorio;
        this.bibliotecaRepositorio = bibliotecaRepositorio;
        this.bibliotecaJogoRepositorio = bibliotecaJogoRepositorio;
        this.familiaRepositorio = familiaRepositorio;
        this.familiaMembrosRepositorio = familiaMembrosRepositorio;
    }

    @Transactional(readOnly = true)
    public List<RecomendacaoDTO> recomendar(Integer usuarioId) {

        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuário não encontrado"));

        ListaDeDesejos lista = listaRepositorio.findByUsuario(usuario)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Lista de desejos não encontrada"));

        List<ListaDeDesejosJogo> desejos =
                listaJogoRepositorio.findByListaDeDesejos(lista);

        if (desejos.isEmpty()) {
            return List.of();
        }

        // Mapeia os jogos desejados pelo usuario
        Map<Integer, String> jogosDesejados = new HashMap<>();

        for (ListaDeDesejosJogo desejo : desejos) {

            Jogo jogo = desejo.getJogo();

            jogosDesejados.put(
                    jogo.getAppid(),
                    jogo.getNome()
            );
        }

        List<RecomendacaoDTO> recomendacoes = new ArrayList<>();

        // Recomenda usuarios que nao possuem familia
        recomendarUsuarios(
                usuarioId,
                jogosDesejados,
                recomendacoes
        );

        // Recomenda familias
        recomendarFamilias(
                usuarioId,
                jogosDesejados,
                recomendacoes
        );

        // Ordena todas as recomendacoes
        recomendacoes.sort(
                Comparator.comparingDouble(
                        RecomendacaoDTO::compatibilidade
                ).reversed()
        );

        return recomendacoes;
    }

    // RECOMENDACAO DE USUARIOS

    private void recomendarUsuarios(
            Integer usuarioId,
            Map<Integer, String> jogosDesejados,
            List<RecomendacaoDTO> recomendacoes) {

        List<Usuario> usuarios = usuarioRepositorio.findAll();

        for (Usuario outroUsuario : usuarios) {

            // Ignora o proprio usuario
            if (outroUsuario.getId().equals(usuarioId)) {
                continue;
            }

            // Ignora usuarios que ja possuem familia
            if (familiaMembrosRepositorio.existsByUsuario(outroUsuario)) {
                continue;
            }

            Set<Integer> jogosUsuario =
                    buscarJogosUsuario(outroUsuario);

            List<String> jogosEncontrados =
                    buscarJogosEmComum(
                            jogosDesejados,
                            jogosUsuario
                    );

            if (jogosEncontrados.isEmpty()) {
                continue;
            }

            double compatibilidade =
                    calcularCompatibilidade(
                            jogosDesejados.keySet(),
                            jogosUsuario
                    );

            RecomendacaoDTO recomendacao = new RecomendacaoDTO(
                    outroUsuario.getId(),
                    outroUsuario.getNome(),
                    TipoRecomendacao.USUARIO,
                    compatibilidade,
                    jogosEncontrados.size(),
                    1,
                    jogosEncontrados
            );

            recomendacoes.add(recomendacao);
        }
    }

    // RECOMENDACAO DE FAMILIAS

    private void recomendarFamilias(
            Integer usuarioId,
            Map<Integer, String> jogosDesejados,
            List<RecomendacaoDTO> recomendacoes) {

        List<Familia> familias = familiaRepositorio.findAll();

        for (Familia familia : familias) {

            List<FamiliaMembros> membros =
                    familiaMembrosRepositorio.findByFamilia(familia);

            // Ignora familias vazias ou completas
            if (membros.isEmpty() || membros.size() >= 6) {
                continue;
            }

            // Verifica se o usuario pertence a essa familia
            boolean propriaFamilia = membros.stream()
                    .anyMatch(membro ->
                            membro.getUsuario()
                                    .getId()
                                    .equals(usuarioId));

            if (propriaFamilia) {
                continue;
            }

            // Unifica as bibliotecas dos integrantes
            Set<Integer> jogosFamilia = new HashSet<>();

            for (FamiliaMembros membro : membros) {

                jogosFamilia.addAll(
                        buscarJogosUsuario(membro.getUsuario())
                );
            }

            List<String> jogosEncontrados =
                    buscarJogosEmComum(
                            jogosDesejados,
                            jogosFamilia
                    );

            if (jogosEncontrados.isEmpty()) {
                continue;
            }

            double compatibilidade =
                    calcularCompatibilidade(
                            jogosDesejados.keySet(),
                            jogosFamilia
                    );

            RecomendacaoDTO recomendacao = new RecomendacaoDTO(
                    familia.getId(),
                    familia.getNomeFamilia(),
                    TipoRecomendacao.FAMILIA,
                    compatibilidade,
                    jogosEncontrados.size(),
                    membros.size(),
                    jogosEncontrados
            );

            recomendacoes.add(recomendacao);
        }
    }

    // BUSCA OS JOGOS DE UM USUARIO

    private Set<Integer> buscarJogosUsuario(Usuario usuario) {

        Set<Integer> jogos = new HashSet<>();

        Optional<Biblioteca> bibliotecaOpt =
                bibliotecaRepositorio.findByUsuario(usuario);

        if (bibliotecaOpt.isEmpty()) {
            return jogos;
        }

        List<BibliotecaJogo> jogosBiblioteca =
                bibliotecaJogoRepositorio.findByBiblioteca(
                        bibliotecaOpt.get()
                );

        for (BibliotecaJogo bibliotecaJogo : jogosBiblioteca) {

            jogos.add(
                    bibliotecaJogo.getJogo().getAppid()
            );
        }

        return jogos;
    }

    // BUSCA OS NOMES DOS JOGOS EM COMUM

    private List<String> buscarJogosEmComum(
            Map<Integer, String> jogosDesejados,
            Set<Integer> biblioteca) {

        List<String> jogosEncontrados = new ArrayList<>();

        for (Integer appid : jogosDesejados.keySet()) {

            if (biblioteca.contains(appid)) {

                jogosEncontrados.add(
                        jogosDesejados.get(appid)
                );
            }
        }

        jogosEncontrados.sort(String::compareToIgnoreCase);

        return jogosEncontrados;
    }

    // CALCULA O PERCENTUAL DE COMPATIBILIDADE

    private double calcularCompatibilidade(
            Set<Integer> listaDeDesejos,
            Set<Integer> biblioteca) {

        if (listaDeDesejos.isEmpty()) {
            return 0.0;
        }

        long jogosEmComum = listaDeDesejos.stream()
                .filter(biblioteca::contains)
                .count();

        return (jogosEmComum * 100.0)
                / listaDeDesejos.size();
    }
}
