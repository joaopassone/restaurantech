package br.com.postech.challenge.restaurantech.dtos;

import br.com.postech.challenge.restaurantech.entities.Cliente;
import br.com.postech.challenge.restaurantech.entities.Endereco;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record ClienteUpdateDTO(
    @NotEmpty(message = "O campo nome deve ser preenchido.")
    String nome,
    @Email(message = "O campo email deve ser preenchido corretamente.")
    @NotEmpty(message = "O campo email deve ser preenchido.")
    String email,
    @NotEmpty(message = "O campo login deve ser preenchido.")
    String login,
    EnderecoDTO endereco
) {
    
    public Cliente ClienteDTOtoCliente() {
        Cliente cliente = new Cliente();
        Endereco enderecoAux = new Endereco();

        enderecoAux.setLogradouro(endereco.logradouro());
        enderecoAux.setNumero(endereco.numero());
        enderecoAux.setComplemento(endereco.complemento());
        enderecoAux.setBairro(endereco.bairro());
        enderecoAux.setCep(endereco.cep());
        enderecoAux.setCidade(endereco.cidade());
        enderecoAux.setEstado(endereco.estado());

        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setLogin(login);
        cliente.setEndereco(enderecoAux);

        return cliente;
    }
}
