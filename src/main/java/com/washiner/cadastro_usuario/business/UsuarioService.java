package com.washiner.cadastro_usuario.business;

import com.washiner.cadastro_usuario.infrastructure.entitys.Usuario;
import com.washiner.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // salvar usuario
    public void salvarUsuario(Usuario usuario){
        usuarioRepository.saveAndFlush(usuario);
    }

    //buscar usuario por email

    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(" Email nao encontrado !"));
    }

    //deletar usuario
    @Transactional
    public void deleterUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);
    }

    //atualizar usuario

    public void atualizarUsuarioPorId(Long id, Usuario usuario){
        Usuario usuarioEntity = usuarioRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuario nao encontrado"));
        Usuario usuarioAtuaizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();
        usuarioRepository.saveAndFlush(usuarioAtuaizado);
    }
}
