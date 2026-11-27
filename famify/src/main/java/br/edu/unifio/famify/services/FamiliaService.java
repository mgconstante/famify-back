package br.edu.unifio.famify.services;

import org.springframework.stereotype.Service;

import br.edu.unifio.famify.entidades.Familia;
import br.edu.unifio.famify.entidades.FamiliaMembros;
import br.edu.unifio.famify.entidades.Usuario;
import br.edu.unifio.famify.exceptions.UsuarioComFamiliaException;
import br.edu.unifio.famify.repositorios.FamiliaMembrosRepositorio;
import br.edu.unifio.famify.repositorios.FamiliaRepositorio;
import br.edu.unifio.famify.repositorios.UsuarioRepositorio;
import jakarta.transaction.Transactional;

@Service 
public class FamiliaService {
    private final FamiliaMembrosRepositorio familiaMembrosRepositorio;
    private final FamiliaRepositorio familiaRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    
    public FamiliaService(
        FamiliaRepositorio familiaRepositorio,
        FamiliaMembrosRepositorio familiaMembrosRepositorio,
        UsuarioRepositorio usuarioRepositorio
    ){
        this.familiaRepositorio = familiaRepositorio;
        this.familiaMembrosRepositorio = familiaMembrosRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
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

        @Transactional
        public void adicionarMembro(Integer usuarioId, Integer familiaId){
            Usuario usuario = usuarioRepositorio.findById(usuarioId).
            orElseThrow(() ->
                new IllegalArgumentException("Usuário não encontrado")
            );

            if(familiaMembrosRepositorio.existsByUsuario(usuario)){
                throw new UsuarioComFamiliaException("Usuário já pertence a uma familia!");
            }

            Familia familia = familiaRepositorio.findById(familiaId).
            orElseThrow(()-> new IllegalArgumentException("Familia não encontrada"));

            FamiliaMembros membro = new FamiliaMembros();
            membro.setUsuario(usuario);
            membro.setFamilia(familia);
            familiaMembrosRepositorio.save(membro);

        }
}
