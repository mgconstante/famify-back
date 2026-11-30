package br.edu.unifio.famify;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GerarSenhaTeste {
     @Test
    void gerarSenha() {
        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String senha = "1234";

        System.out.println(encoder.encode(senha));
    }
}
