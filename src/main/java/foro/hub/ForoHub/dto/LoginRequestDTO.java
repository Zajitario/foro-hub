package foro.hub.ForoHub.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
    @NotBlank String nombre,
    @NotBlank String password
) {}

