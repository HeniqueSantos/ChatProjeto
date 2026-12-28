package dev.rick.chat.service;


import dev.rick.chat.entity.Usuario;
import dev.rick.chat.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario findByEmail(String email){
        Optional<Usuario> usuarioAchado = usuarioRepository.findByEmail(email);

        if (usuarioAchado.isEmpty()){
            throw new RuntimeException("Email não encontrado");
        }

        return usuarioAchado.get();
    }

    public Usuario findById(Long id){
        Optional<Usuario> idAchado = usuarioRepository.findById(id);

        if (idAchado.isEmpty()){
            throw new RuntimeException("Id não encontrado");
        }

        return idAchado.get();
    }

    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    public Usuario criarUsuario(Usuario usuario){

        if (usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new RuntimeException("Email existente");
        }
        return usuarioRepository.save(usuario);
    }
}
