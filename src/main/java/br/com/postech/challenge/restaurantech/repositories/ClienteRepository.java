package br.com.postech.challenge.restaurantech.repositories;

import java.util.List;
import java.util.Optional;

import br.com.postech.challenge.restaurantech.dtos.ClienteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.entities.Cliente;
import br.com.postech.challenge.restaurantech.entities.Usuario;

public interface ClienteRepository {

    Optional<ClienteGetDTO> findById(Long id);
    List<ClienteGetDTO> findByName(String name);
    List<ClienteGetDTO> findAll(int size, int offset);
    Integer save(Cliente cliente, Long endereco_id);
    Integer updateCliente(Cliente cliente, Long id);
    Integer updatePassword(PasswordDTO newPassword, Long id);
    Integer delete(Long id);
    Long getEnderecoId(Long id);
    Optional<Usuario> findByLogin(String login);
}
