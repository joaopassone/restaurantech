package br.com.postech.challenge.restaurantech.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.postech.challenge.restaurantech.dtos.ClienteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.ClienteSaveDTO;
import br.com.postech.challenge.restaurantech.dtos.ClienteUpdateDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.entities.Cliente;
import br.com.postech.challenge.restaurantech.repositories.ClienteRepository;
import br.com.postech.challenge.restaurantech.repositories.EnderecoRepository;
import br.com.postech.challenge.restaurantech.security.SecurityConfiguration;
import br.com.postech.challenge.restaurantech.services.exceptions.ResourceNotFoundException;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private  final SecurityConfiguration securityConfiguration;

    public ClienteService(ClienteRepository clienteRepository, EnderecoRepository enderecoRepository, SecurityConfiguration securityConfiguration) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.securityConfiguration = securityConfiguration;
    }

    public List<ClienteGetDTO> findAllClientes(int page, int size) {

        int offset = (page - 1) * size;
        return this.clienteRepository.findAll(size, offset);
    }

    public Optional<ClienteGetDTO> findClienteById(Long id) {

        return Optional.ofNullable(this.clienteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado")));
    }

    public List<ClienteGetDTO> findClienteByName(String name) {

        return this.clienteRepository.findByName(name);
    }

    @Transactional
    public void saveCliente(ClienteSaveDTO clienteDTO) {

        Long endereco_id = enderecoRepository.save(clienteDTO.endereco());

        Cliente cliente = clienteDTO.clienteDTOtoCliente();
        cliente.setSenha(encodePassword(cliente.getSenha()));
        this.clienteRepository.save(cliente, endereco_id);
    }

    @Transactional
    public void updateCliente(ClienteUpdateDTO clienteDTO, Long id) {

        Cliente cliente = clienteDTO.ClienteDTOtoCliente();

        var update = this.clienteRepository.updateCliente(cliente, id);

        if (update == 0) {
            throw new ResourceNotFoundException("Cliente não encontrado");
        }

        Long endereco_id = this.clienteRepository.getEnderecoId(id);

        if (endereco_id != null) {
            this.enderecoRepository.updateEndereco(clienteDTO.endereco(), endereco_id);
        }
    }

    public void updatePassword(PasswordDTO newPassword, Long id) {

        String encondedPassword = encodePassword(newPassword.password());
        PasswordDTO encodeded = new PasswordDTO(encondedPassword);
        
        var update = this.clienteRepository.updatePassword(encodeded, id);

        if (update == 0) {
            throw new ResourceNotFoundException("Cliente não encontrado");
        }
    }

    @Transactional
    public void deleteCliente(Long id) {
        Long endereco_id = null;
        
        try {
            endereco_id = this.clienteRepository.getEnderecoId(id);
        } finally {

            var delete = this.clienteRepository.delete(id);

            if (delete == 0) {
                throw new ResourceNotFoundException("Cliente não encontrado");
            }

            if (endereco_id != null) {
                this.enderecoRepository.delete(endereco_id);
            }
        }
    }

    public String encodePassword(String senha) {
        return securityConfiguration.passwordEncoder().encode(senha);
    }
}
