package br.com.postech.challenge.restaurantech.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.entities.DonoRestaurante;
import br.com.postech.challenge.restaurantech.entities.Usuario;

@Repository
public class DonoRestauranteRepositoryImp implements DonoRestauranteRepository {
    
    private final JdbcClient jdbcClient;

    public DonoRestauranteRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<DonoRestauranteGetDTO> findById(Long id) {
        return this.jdbcClient
            .sql(
                """
                SELECT  d.id,
                        d.nome,
                        d.email,
                        d.data_ultima_atualizacao,
                        e.logradouro,
                        e.numero,
                        e.complemento,
                        e.bairro,
                        e.cep,
                        e.cidade,
                        e.estado
                FROM donos_restaurante d
                LEFT JOIN enderecos e ON d.endereco_id = e.id
                WHERE d.id = :id
                """
            )
            .param("id", id)
            .query(DonoRestauranteGetDTO.class)
            .optional();
    }

     @Override
    public List<DonoRestauranteGetDTO> findByName(String name) {
        return this.jdbcClient
            .sql(
                """
                SELECT  d.id,
                        d.nome,
                        d.email,
                        d.data_ultima_atualizacao,
                        e.logradouro,
                        e.numero,
                        e.complemento,
                        e.bairro,
                        e.cep,
                        e.cidade,
                        e.estado
                FROM donos_restaurante d
                LEFT JOIN enderecos e ON d.endereco_id = e.id
                WHERE LOWER(d.nome) LIKE :name
                """
            )
            .param("name", '%' + name.toLowerCase() + '%')
            .query(DonoRestauranteGetDTO.class)
            .list();
    }

    @Override
    public List<DonoRestauranteGetDTO> findAll(int size, int offset) {
        return this.jdbcClient
            .sql(
                """
                SELECT  d.id,
                        d.nome,
                        d.email,
                        d.data_ultima_atualizacao,
                        e.logradouro,
                        e.numero,
                        e.complemento,
                        e.bairro,
                        e.cep,
                        e.cidade,
                        e.estado
                FROM donos_restaurante d
                LEFT JOIN enderecos e ON d.endereco_id = e.id
                LIMIT :size OFFSET :offset
                """
            )
            .param("size", size)
            .param("offset", offset)
            .query(DonoRestauranteGetDTO.class)
            .list();
    }

    @Override
    public Integer save(DonoRestaurante cliente, Long endereco_id) {
        return this.jdbcClient
            .sql("INSERT INTO donos_restaurante (nome, email, login, senha, data_ultima_atualizacao, endereco_id) VALUES (:nome, :email, :login, :senha, :data_ultima_atualizacao, :endereco_id)")
            .param("nome", cliente.getNome())
            .param("email", cliente.getEmail())
            .param("login", cliente.getLogin())
            .param("senha", cliente.getSenha())
            .param("data_ultima_atualizacao", LocalDate.now())
            .param("endereco_id", endereco_id)
            .update();
    }

    @Override
    public Integer updateDonoRestaurante(DonoRestaurante cliente, Long id) {
        return this.jdbcClient
            .sql("UPDATE donos_restaurante SET nome = :nome, email = :email, login = :login, data_ultima_atualizacao = :data_ultima_atualizacao  WHERE id = :id")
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
            .sql("UPDATE donos_restaurante SET senha = :senha, data_ultima_atualizacao = :data_ultima_atualizacao WHERE id = :id")
            .param("id", id)
            .param("senha", newPassword.password())
            .param("data_ultima_atualizacao", LocalDate.now())
            .update();
    }

    @Override
    public Integer delete(Long id) {
        return this.jdbcClient
            .sql("DELETE FROM donos_restaurante WHERE id = :id")
            .param("id", id)
            .update();
    }

    @Override
    public Long getEnderecoId(Long id) {
        return this.jdbcClient
            .sql("SELECT endereco_id FROM donos_restaurante WHERE id = :id")
            .param("id", id)
            .query(Long.class)
            .single();
    }

    @Override
    public Optional<Usuario> findByLogin(String login) {
        return this.jdbcClient
            .sql("SELECT * FROM donos_restaurante WHERE login = :login")
            .param("login", login)
            .query(Usuario.class)
            .optional();
    }
}
