package br.com.postech.challenge.restaurantech.repositories;

import java.util.Optional;

import br.com.postech.challenge.restaurantech.entities.Usuario;

public interface UsuarioRespository {
    <T> Optional<Usuario> findByLogin(String login);
}
