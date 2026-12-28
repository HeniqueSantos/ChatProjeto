package dev.rick.chat.controller;

import dev.rick.chat.entity.Usuario;
import dev.rick.chat.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping()
    public List<Usuario> listarUsuario(){
        return usuarioService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> findById(@PathVariable Long id){
        Usuario idAchado = usuarioService.findById(id);

        return  ResponseEntity.ok(idAchado);
    }

    @PostMapping()
    public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuario){
        Usuario novoUsuario = usuarioService.criarUsuario(usuario);

        return ResponseEntity.ok(novoUsuario);
    }


}
