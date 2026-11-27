package br.edu.unifio.famify.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Familia {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY )
    private Integer id;

    @OneToOne
    @JoinColumn (name = "usuario_id")
    private Usuario usuario;

    private String nomeFamilia;
}
