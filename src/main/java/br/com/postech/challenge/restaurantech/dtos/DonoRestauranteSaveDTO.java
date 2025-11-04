package br.com.postech.challenge.restaurantech.dtos;

import br.com.postech.challenge.restaurantech.entities.DonoRestaurante;
import br.com.postech.challenge.restaurantech.entities.Endereco;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record DonoRestauranteSaveDTO(
    @NotEmpty(message = "O campo nome deve ser preenchido.")
    String nome,
    @Email
    @NotEmpty(message = "O campo email deve ser preenchido.")
    String email,
    @NotEmpty(message = "O campo login deve ser preenchido.")
    String login,
    @NotEmpty(message = "O campo senha deve ser preenchido.")
    String senha,
    EnderecoDTO endereco
) {
    
    public DonoRestaurante donoRestauranteDTOtoDonoRestaurante() {
        DonoRestaurante donoRestaurante = new DonoRestaurante();
        Endereco enderecoAux = new Endereco();

        enderecoAux.setLogradouro(endereco.logradouro());
        enderecoAux.setNumero(endereco.numero());
        enderecoAux.setComplemento(endereco.complemento());
        enderecoAux.setBairro(endereco.bairro());
        enderecoAux.setCep(endereco.cep());
        enderecoAux.setCidade(endereco.cidade());
        enderecoAux.setEstado(endereco.estado());

        donoRestaurante.setNome(nome);
        donoRestaurante.setEmail(email);
        donoRestaurante.setLogin(login);
        donoRestaurante.setSenha(senha);
        donoRestaurante.setEndereco(enderecoAux);

        return donoRestaurante;
    }
}
