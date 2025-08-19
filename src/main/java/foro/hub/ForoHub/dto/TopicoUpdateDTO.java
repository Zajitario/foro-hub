package foro.hub.ForoHub.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicoUpdateDTO(
    @NotBlank String titulo,
    @NotBlank String mensaje,
    @NotBlank String autor,
    @NotBlank String curso,
    @NotBlank String estado
) {}

