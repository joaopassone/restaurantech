package br.com.postech.challenge.restaurantech.repositories;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import br.com.postech.challenge.restaurantech.dtos.EnderecoDTO;

@Repository
public class EnderecoRepositoryImp implements EnderecoRepository {
    
    private final JdbcClient jdbcClient;

    public EnderecoRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Long save(EnderecoDTO endereco) {
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();

        this.jdbcClient
            .sql("INSERT INTO enderecos (logradouro, numero, complemento, bairro, cep, cidade, estado) VALUES (:logradouro, :numero, :complemento, :bairro, :cep, :cidade, :estado)")
            .param("logradouro", endereco.logradouro())
            .param("numero", endereco.numero())
            .param("complemento", endereco.complemento())
            .param("bairro", endereco.bairro())
            .param("cep", endereco.cep())
            .param("cidade", endereco.cidade())
            .param("estado", endereco.estado())
            .update(keyHolder);

        return keyHolder.getKey().longValue();
    }

    @Override
    public Integer updateEndereco(EnderecoDTO endereco, Long id) {
        return this.jdbcClient
            .sql("UPDATE enderecos SET logradouro = :logradouro, numero = :numero, complemento = :complemento, bairro = :bairro, cep = :cep, cidade = :cidade, estado = :estado WHERE id = :id")
            .param("id", id)
            .param("logradouro", endereco.logradouro())
            .param("numero", endereco.numero())
            .param("complemento", endereco.complemento())
            .param("bairro", endereco.bairro())
            .param("cep", endereco.cep())
            .param("cidade", endereco.cidade())
            .param("estado", endereco.estado())
            .update();
    }

    @Override
    public Integer delete(Long id) {
        return this.jdbcClient
            .sql("DELETE FROM enderecos WHERE id = :id")
            .param("id", id)
            .update();
    }
}
