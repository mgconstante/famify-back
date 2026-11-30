package br.edu.unifio.famify.dto;

import java.util.List;
import br.edu.unifio.famify.enums.TipoRecomendacao;

public record RecomendacaoDTO(
    Integer id,
    String nome,
    TipoRecomendacao tipo,
    double compatibilidade,
    Integer quantidadeJogos,
    Integer quantidadeMembros,
    List<String> jogosEmComum
) {}