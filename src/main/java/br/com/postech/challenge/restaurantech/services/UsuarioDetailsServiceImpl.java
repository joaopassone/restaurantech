package br.com.postech.challenge.restaurantech.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.postech.challenge.restaurantech.entities.Usuario;
import br.com.postech.challenge.restaurantech.repositories.UsuarioRepositoryImp;
import br.com.postech.challenge.restaurantech.security.UsuarioDetailsImpl;

@Service
public class UsuarioDetailsServiceImpl implements UserDetailsService {
    
    private UsuarioRepositoryImp usuarioRepositoryImp;

    public UsuarioDetailsServiceImpl(UsuarioRepositoryImp usuarioRepositoryImp) {
        this.usuarioRepositoryImp = usuarioRepositoryImp;
    }
    
    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Usuario user = usuarioRepositoryImp.findByLogin(login).orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
        return new UsuarioDetailsImpl(user);
    }
}
