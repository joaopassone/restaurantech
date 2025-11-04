package br.com.postech.challenge.restaurantech.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import br.com.postech.challenge.restaurantech.entities.Usuario;

@Repository
public class UsuarioRepositoryImp implements UsuarioRespository {

    private ClienteRepositoryImp clienteRepositoryImp;
    private DonoRestauranteRepositoryImp donoRestauranteRepositoryImp;
    
    public UsuarioRepositoryImp(ClienteRepositoryImp clienteRepositoryImp,
            DonoRestauranteRepositoryImp donoRestauranteRepositoryImp) {
        this.clienteRepositoryImp = clienteRepositoryImp;
        this.donoRestauranteRepositoryImp = donoRestauranteRepositoryImp;
    }

    @Override
    public Optional<Usuario> findByLogin(String login) {
            Optional<Usuario> usuario = clienteRepositoryImp.findByLogin(login);

            if (!usuario.isEmpty()) {
                return usuario;
            }

            usuario = donoRestauranteRepositoryImp.findByLogin(login);

            if (!usuario.isEmpty()) {
                return usuario;
            }


        return Optional.empty();
    } 
}
