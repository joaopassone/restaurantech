package br.com.postech.challenge.restaurantech.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import br.com.postech.challenge.restaurantech.entities.Cliente;
import br.com.postech.challenge.restaurantech.entities.DonoRestaurante;
import br.com.postech.challenge.restaurantech.entities.Usuario;
import br.com.postech.challenge.restaurantech.enums.UsuarioRole;
import lombok.Getter;

@Getter
public class UsuarioDetailsImpl implements UserDetails {
    private Usuario usuario;

    public UsuarioDetailsImpl(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<UsuarioRole> roles = new ArrayList<>();
        
        if (usuario instanceof Cliente) {
            roles.add(UsuarioRole.ROLE_CLIENTE);
        }

        if (usuario instanceof DonoRestaurante) {
            roles.add(UsuarioRole.ROLE_DONO_RESTAURANTE);
        }

        return roles.stream().map(role -> new SimpleGrantedAuthority(role.toString())).collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return usuario.getSenha();
    }

    @Override
    public String getUsername() {
        return usuario.getLogin();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
