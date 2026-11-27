package br.edu.unifio.famify.services;

import org.springframework.stereotype.Service;

import br.edu.unifio.famify.entidades.Familia;
import br.edu.unifio.famify.entidades.FamiliaMembros;
import br.edu.unifio.famify.entidades.Usuario;
import br.edu.unifio.famify.exceptions.UsuarioComFamiliaException;
import br.edu.unifio.famify.repositorios.FamiliaMembrosRepositorio;
import br.edu.unifio.famify.repositorios.FamiliaRepositorio;
import jakarta.transaction.Transactional;

@Service 
public class FamiliaService {
    private final FamiliaMembrosRepositorio familiaMembrosRepositorio;
    private final FamiliaRepositorio familiaRepositorio;

    public FamiliaService(
        FamiliaRepositorio familiaRepositorio,
        FamiliaMembrosRepositorio familiaMembrosRepositorio
    ){
        this.familiaRepositorio = familiaRepositorio;
        this.familiaMembrosRepositorio = familiaMembrosRepositorio;
    }
        @Transactional 
        public Familia criarFamilia(Usuario usuarioid, String nomeFamilia){
            if(familiaMembrosRepositorio.existsByUsuario(usuarioid)){
                throw new UsuarioComFamiliaException("Usuário já pertence a uma familia!");
            }
            Familia familia = new Familia();
            familia.setUsuario(usuarioid);
            familia.setNomeFamilia(nomeFamilia);
            Familia familiaSalva = familiaRepositorio.save(familia);

            FamiliaMembros membro = new FamiliaMembros();
            membro.setFamilia(familia);
            membro.setUsuario(usuarioid);

            familiaMembrosRepositorio.save(membro);
            return familiaSalva;
        }
}
