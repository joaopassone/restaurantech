package br.com.postech.challenge.restaurantech.dtos;

import java.util.List;

public record ValidationErrorDTO(List<String> errors, int status) {}
