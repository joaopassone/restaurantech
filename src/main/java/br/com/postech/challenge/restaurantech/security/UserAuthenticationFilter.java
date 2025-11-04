package br.com.postech.challenge.restaurantech.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.postech.challenge.restaurantech.entities.Usuario;
import br.com.postech.challenge.restaurantech.repositories.UsuarioRepositoryImp;
import br.com.postech.challenge.restaurantech.services.JwtTokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class UserAuthenticationFilter extends OncePerRequestFilter {

    private JwtTokenService jwtTokenService;

    private UsuarioRepositoryImp usuarioRepositoryImp;

    public UserAuthenticationFilter(JwtTokenService jwtTokenService, UsuarioRepositoryImp usuarioRepositoryImp) {
        this.jwtTokenService = jwtTokenService;
        this.usuarioRepositoryImp = usuarioRepositoryImp;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // Verifica se o endpoint requer autenticação antes de processar a requisição

        String token = recoveryToken(request); // Recupera o token do cabeçalho Authorization da requisição
        if (token != null) {
            String subject = jwtTokenService.getSubjectFromToken(token); // Obtém o assunto (neste caso, o nome de usuário) do token
            Usuario user = usuarioRepositoryImp.findByLogin(subject).get(); // Busca o usuário pelo email (que é o assunto do token)
            UsuarioDetailsImpl userDetails = new UsuarioDetailsImpl(user); // Cria um UserDetails com o usuário encontrado

            // Cria um objeto de autenticação do Spring Security
            Authentication authentication =
                    new UsernamePasswordAuthenticationToken(userDetails.getUsername(), null, userDetails.getAuthorities());

            // Define o objeto de autenticação no contexto de segurança do Spring Security
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        filterChain.doFilter(request, response); // Continua o processamento da requisição
    }

    // Recupera o token do cabeçalho Authorization da requisição
    private String recoveryToken(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null) {
            return authorizationHeader.replace("Bearer ", "");
        }
        return null;
    }
}