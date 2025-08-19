package foro.hub.ForoHub.controller;

import foro.hub.ForoHub.domain.usuario.Usuario;
import foro.hub.ForoHub.domain.usuario.UsuarioRepository;
import foro.hub.ForoHub.dto.LoginRequestDTO;
import foro.hub.ForoHub.infra.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthController {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginRequest) {
        Usuario usuario = usuarioRepository.findByNombre(loginRequest.nombre())
                .orElse(null);
        if (usuario == null || !passwordEncoder.matches(loginRequest.password(), usuario.getPassword())) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
        String token = jwtService.generateToken(usuario.getNombre());
        return ResponseEntity.ok(token);
    }
}

