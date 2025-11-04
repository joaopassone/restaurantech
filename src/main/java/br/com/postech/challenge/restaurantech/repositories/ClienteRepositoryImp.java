package br.com.postech.challenge.restaurantech.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.postech.challenge.restaurantech.dtos.ClienteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.entities.Cliente;
import br.com.postech.challenge.restaurantech.entities.Usuario;

@Repository
public class ClienteRepositoryImp implements ClienteRepository {
    
    private final JdbcClient jdbcClient;

    public ClienteRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<ClienteGetDTO> findById(Long id) {
        return this.jdbcClient
            .sql(
                """
                SELECT  c.id,
                        c.nome,
                        c.email,
                        c.data_ultima_atualizacao,
                        e.logradouro,
                        e.numero,
                        e.complemento,
                        e.bairro,
                        e.cep,
                        e.cidade,
                        e.estado
                FROM clientes c
                LEFT JOIN enderecos e ON c.endereco_id = e.id
                WHERE c.id = :id
                """
            )
            .param("id", id)
            .query(ClienteGetDTO.class)
            .optional();
    }

    @Override
    public List<ClienteGetDTO> findByName(String name) {
        return this.jdbcClient
            .sql(
                """
                SELECT  c.id,
                        c.nome,
                        c.email,
                        c.data_ultima_atualizacao,
                        e.logradouro,
                        e.numero,
                        e.complemento,
                        e.bairro,
                        e.cep,
                        e.cidade,
                        e.estado
                FROM clientes c
                LEFT JOIN enderecos e ON c.endereco_id = e.id
                WHERE LOWER(c.nome) LIKE :name
                """
            )
            .param("name", '%' + name.toLowerCase() + '%')
            .query(ClienteGetDTO.class)
            .list();
    }

    @Override
    public List<ClienteGetDTO> findAll(int size, int offset) {
        return this.jdbcClient
            .sql(
                """
                SELECT  c.id,
                        c.nome,
                        c.email,
                        c.data_ultima_atualizacao,
                        e.logradouro,
                        e.numero,
                        e.complemento,
                        e.bairro,
                        e.cep,
                        e.cidade,
                        e.estado
                FROM clientes c
                LEFT JOIN enderecos e ON c.endereco_id = e.id
                LIMIT :size OFFSET :offset
                """
            )
            .param("size", size)
            .param("offset", offset)
            .query(ClienteGetDTO.class)
            .list();
    }

    @Override
    public Integer save(Cliente cliente, Long endereco_id) {
        return this.jdbcClient
            .sql("INSERT INTO clientes (nome, email, login, senha, data_ultima_atualizacao, endereco_id) VALUES (:nome, :email, :login, :senha, :data_ultima_atualizacao, :endereco_id)")
            .param("nome", cliente.getNome())
            .param("email", cliente.getEmail())
            .param("login", cliente.getLogin())
            .param("senha", cliente.getSenha())
            .param("data_ultima_atualizacao", LocalDate.now())
            .param("endereco_id", endereco_id)
            .update();
    }

    @Override
    public Integer updateCliente(Cliente cliente, Long id) {
        return this.jdbcClient
            .sql("UPDATE clientes SET nome = :nome, email = :email, login = :login, data_ultima_atualizacao = :data_ultima_atualizacao  WHERE id = :id")
            .param("id", id)
            .param("nome", cliente.getNome())
            .param("email", cliente.getEmail())
            .param("login", cliente.getLogin())
            .param("data_ultima_atualizacao", LocalDate.now())
            .update();
    }

    @Override
    public Integer updatePassword(PasswordDTO newPassword, Long id) {
        return this.jdbcClient
            .sql("UPDATE clientes SET senha = :senha, data_ultima_atualizacao = :data_ultima_atualizacao WHERE id = :id")
            .param("id", id)
            .param("senha", newPassword.password())
            .param("data_ultima_atualizacao", LocalDate.now())
            .update();
    }

    @Override
    public Integer delete(Long id) {
        return this.jdbcClient
            .sql("DELETE FROM clientes WHERE id = :id")
            .param("id", id)
            .update();
    }

    @Override
    public Long getEnderecoId(Long id) {
        return this.jdbcClient
            .sql("SELECT endereco_id FROM clientes WHERE id = :id")
            .param("id", id)
            .query(Long.class)
            .single();
    }

    @Override
    public Optional<Usuario> findByLogin(String login) {
        return this.jdbcClient
            .sql("SELECT * FROM clientes WHERE login = :login")
            .param("login", login)
            .query(Usuario.class)
            .optional();
    }
}
