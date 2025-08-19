package foro.hub.ForoHub.dto;

import java.time.LocalDateTime;

public record TopicoListDTO(
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion,
    String estado,
    String autor,
    String curso
) {}

