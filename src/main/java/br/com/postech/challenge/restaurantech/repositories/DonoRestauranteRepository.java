package br.com.postech.challenge.restaurantech.repositories;

import java.util.List;
import java.util.Optional;

import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.entities.DonoRestaurante;
import br.com.postech.challenge.restaurantech.entities.Usuario;

public interface DonoRestauranteRepository {

    Optional<DonoRestauranteGetDTO> findById(Long id);
    List<DonoRestauranteGetDTO> findByName(String name);
    List<DonoRestauranteGetDTO> findAll(int size, int offset);
    Integer save(DonoRestaurante donoRestaurante, Long endereco_id);
    Integer updateDonoRestaurante(DonoRestaurante donoRestaurante, Long id);
    Integer updatePassword(PasswordDTO newPassword, Long id);
    Integer delete(Long id);
    Long getEnderecoId(Long id);
    Optional<Usuario> findByLogin(String login);
}
