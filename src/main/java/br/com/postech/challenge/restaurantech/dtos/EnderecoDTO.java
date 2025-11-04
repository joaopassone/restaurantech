package br.com.postech.challenge.restaurantech.dtos;

import jakarta.validation.constraints.NotEmpty;

public record EnderecoDTO(

    @NotEmpty(message = "O campo logradouro deve ser preenchido.")
    String logradouro,
    Integer numero,
    String complemento,
    @NotEmpty(message = "O campo bairro deve ser preenchido.")
    String bairro,
    @NotEmpty(message = "O campo cep deve ser preenchido.")
    String cep,
    @NotEmpty(message = "O campo cidade deve ser preenchido.")
    String cidade,
    @NotEmpty(message = "O campo estado deve ser preenchido.")
    String estado
) {}
