package foro.hub.ForoHub.controller;

import foro.hub.ForoHub.domain.usuario.Usuario;
import foro.hub.ForoHub.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder passwordEncoder;

    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        usuario = new Usuario(
            usuario.getNombre(),
            usuario.getEmail(),
            passwordEncoder.encode(usuario.getPassword())
        );
        return usuarioRepository.save(usuario);
    }
}