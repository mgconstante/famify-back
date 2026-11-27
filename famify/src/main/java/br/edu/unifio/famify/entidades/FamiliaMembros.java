package br.edu.unifio.famify.entidades;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
@Getter
@Setter
public class FamiliaMembros {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY )
    private Integer id;

    @ManyToOne 
    @JoinColumn (name = "familia_id", nullable = false)
    private Familia familia;

    @OneToOne 
    @JoinColumn (name = "usuario_id", unique = true, nullable = false)
    private Usuario usuario;
}
