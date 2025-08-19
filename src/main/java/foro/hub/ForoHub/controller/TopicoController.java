package foro.hub.ForoHub.controller;

import foro.hub.ForoHub.domain.topico.Topico;
import foro.hub.ForoHub.domain.topico.TopicoRepository;
import foro.hub.ForoHub.domain.usuario.Usuario;
import foro.hub.ForoHub.domain.usuario.UsuarioRepository;
import foro.hub.ForoHub.dto.TopicoRequestDTO;
import foro.hub.ForoHub.dto.TopicoListDTO;
import foro.hub.ForoHub.dto.TopicoUpdateDTO;
import foro.hub.ForoHub.infra.exceptions.DuplicadoException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<TopicoListDTO> listar(){
        return topicoRepository.findAll().stream()
                .map(topico -> new TopicoListDTO(
                        topico.getTitulo(),
                        topico.getMensaje(),
                        topico.getFechaCreacion(),
                        topico.getEstado(),
                        topico.getAutor().getNombre(),
                        topico.getCurso()
                ))
                .toList();
    }

    @Transactional
    @PostMapping
    public ResponseEntity<Topico> crear(@RequestBody @Valid TopicoRequestDTO datos){
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            throw new DuplicadoException("Topico duplicado");
        }
        Usuario usuario = usuarioRepository.findByNombre(datos.autor())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + datos.autor()));
        Topico topico = new Topico(datos.titulo(), datos.mensaje(), usuario, datos.curso());
        topicoRepository.save(topico);
        return ResponseEntity.ok(topico);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoListDTO> detalle(@PathVariable Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado: " + id));
        TopicoListDTO dto = new TopicoListDTO(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getEstado(),
                topico.getAutor().getNombre(),
                topico.getCurso()
        );
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoListDTO> actualizar(@PathVariable Long id, @RequestBody @Valid TopicoUpdateDTO datos) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Topico topico = topicoOptional.get();
        // Verificar duplicados (excluyendo el mismo tópico)
        boolean duplicado = topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje()) &&
                !(topico.getTitulo().equals(datos.titulo()) && topico.getMensaje().equals(datos.mensaje()));
        if (duplicado) {
            throw new DuplicadoException("Topico duplicado");
        }
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setEstado(datos.estado());
        topico.setCurso(datos.curso());
        topicoRepository.save(topico);
        TopicoListDTO dto = new TopicoListDTO(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getEstado(),
                topico.getAutor().getNombre(),
                topico.getCurso()
        );
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
