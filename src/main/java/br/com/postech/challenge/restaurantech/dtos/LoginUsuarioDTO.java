package br.com.postech.challenge.restaurantech.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record LoginUsuarioDTO(
    @NotEmpty(message = "O campo login deve ser preenchido.")
    String login,
    @Size(min = 6, message = "O campo de senha deve conter no mínimo 6 caracteres.")
    @NotEmpty(message = "O campo senha deve ser preenchido.")
    String senha
) {}
