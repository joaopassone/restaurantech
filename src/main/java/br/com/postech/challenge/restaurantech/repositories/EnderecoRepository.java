package br.com.postech.challenge.restaurantech.repositories;

import br.com.postech.challenge.restaurantech.dtos.EnderecoDTO;

public interface EnderecoRepository {
    
    Long save(EnderecoDTO endereco);
    Integer updateEndereco(EnderecoDTO endereco, Long id);
    Integer delete(Long id);
}
