package br.com.postech.challenge.restaurantech.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteSaveDTO;
import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteUpdateDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.entities.DonoRestaurante;
import br.com.postech.challenge.restaurantech.repositories.DonoRestauranteRepository;
import br.com.postech.challenge.restaurantech.repositories.EnderecoRepository;
import br.com.postech.challenge.restaurantech.security.SecurityConfiguration;
import br.com.postech.challenge.restaurantech.services.exceptions.ResourceNotFoundException;

@Service
public class DonoRestauranteService {

    private final DonoRestauranteRepository donoRestauranteRepository;
    private final EnderecoRepository enderecoRepository;
    private final SecurityConfiguration securityConfiguration;

    public DonoRestauranteService(DonoRestauranteRepository donoRestauranteRepository, EnderecoRepository enderecoRepository, SecurityConfiguration securityConfiguration) {
        this.donoRestauranteRepository = donoRestauranteRepository;
        this.enderecoRepository = enderecoRepository;
        this.securityConfiguration = securityConfiguration;
    }

    public List<DonoRestauranteGetDTO> findAllDonosRestaurante(int page, int size) {

        int offset = (page - 1) * size;
        return this.donoRestauranteRepository.findAll(size, offset);
    }

    public Optional<DonoRestauranteGetDTO> findDonoRestauranteById(Long id) {

        return Optional.ofNullable(this.donoRestauranteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Dono do Restaurante não encontrado")));
    }

    public List<DonoRestauranteGetDTO> findDonoRestauranteByName(String name) {

        return this.donoRestauranteRepository.findByName(name);
    }

    @Transactional
    public void saveDonoRestaurante(DonoRestauranteSaveDTO donoRestauranteDTO) {

        Long endereco_id = enderecoRepository.save(donoRestauranteDTO.endereco());

        DonoRestaurante donoRestaurante = donoRestauranteDTO.donoRestauranteDTOtoDonoRestaurante();
        donoRestaurante.setSenha(encodePassword(donoRestaurante.getSenha()));
        this.donoRestauranteRepository.save(donoRestaurante, endereco_id);
    }

    @Transactional
    public void updateDonoRestaurante(DonoRestauranteUpdateDTO donoRestauranteDTO, Long id) {

        DonoRestaurante donoRestaurante = donoRestauranteDTO.DonoRestauranteDTOtoDonoRestaurante();

        var update = this.donoRestauranteRepository.updateDonoRestaurante(donoRestaurante, id);

        if (update == 0) {
            throw new ResourceNotFoundException("Dono do Restaurante não encontrado");
        }

        Long endereco_id = this.donoRestauranteRepository.getEnderecoId(id);

        if (endereco_id != null) {
            this.enderecoRepository.updateEndereco(donoRestauranteDTO.endereco(), endereco_id);
        }
    }

    public void updatePassword(PasswordDTO newPassword, Long id) {

        String encondedPassword = encodePassword(newPassword.password());
        PasswordDTO encodeded = new PasswordDTO(encondedPassword);

        var update = this.donoRestauranteRepository.updatePassword(encodeded, id);

        if (update == 0) {
            throw new ResourceNotFoundException("Dono do Restaurante não encontrado");
        }
    }

    @Transactional
    public void deleteDonoRestaurante(Long id) {
       Long endereco_id = null;
        
        try {
            endereco_id = this.donoRestauranteRepository.getEnderecoId(id);
        } finally {

            var delete = this.donoRestauranteRepository.delete(id);

            if (delete == 0) {
                throw new ResourceNotFoundException("Dono do Restaurante não encontrado");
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
