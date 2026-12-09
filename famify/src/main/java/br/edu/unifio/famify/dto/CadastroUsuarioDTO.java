package br.edu.unifio.famify.dto;

public record CadastroUsuarioDTO(
    String usuario, 
    String nome,
    String senha,
    String steamId,
    String email
) {
    
}