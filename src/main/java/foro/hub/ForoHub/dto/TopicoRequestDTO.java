package foro.hub.ForoHub.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record TopicoRequestDTO (
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank LocalDateTime fechaCreacion,
        @NotBlank String autor,
        @NotBlank String curso
){}