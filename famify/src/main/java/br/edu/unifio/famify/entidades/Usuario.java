package br.edu.unifio.famify.entidades;

import br.edu.unifio.famify.enums.Perfil;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Usuario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    @Column(name = "usuario",unique = true, nullable = false)
    private String usuario;
    private String senha;
    @Column(name = "steam_id",unique = true, nullable = false)
    private String steamId;
    @Column(unique=true)
    private String email;
    @Enumerated(EnumType.STRING)
    private Perfil perfil = Perfil.USER;
}
