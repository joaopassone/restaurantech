package br.com.postech.challenge.restaurantech.dtos;

import jakarta.validation.constraints.Size;

public record PasswordDTO(
    @Size(min = 6, message = "O campo de senha deve conter no mínimo 6 caracteres.")
    String password
) {}
