package br.edu.unifio.famify.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CadastroUsuarioDTO(
    @NotBlank
    @Size(min=3, max=30)
    String usuario,

    @NotBlank
    @Size(max=100) 
    String nome,

    @NotBlank
    @Size(min=6,max=32)
    String senha,
    
    @NotBlank
    @Pattern(regexp="[0-9]{17}")
    String steamId,
    
    @NotBlank
    @Email
    String email
) {
    
}