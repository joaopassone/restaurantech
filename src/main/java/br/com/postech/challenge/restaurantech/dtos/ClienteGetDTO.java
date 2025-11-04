package br.com.postech.challenge.restaurantech.dtos;

public record ClienteGetDTO(
    Long id,
    String nome,
    String email,
    String logradouro,
    Integer numero,
    String complemento,
    String bairro,
    String cep,
    String cidade,
    String estado
) {}
