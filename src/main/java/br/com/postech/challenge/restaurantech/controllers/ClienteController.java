package br.com.postech.challenge.restaurantech.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.postech.challenge.restaurantech.dtos.ClienteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.ClienteSaveDTO;
import br.com.postech.challenge.restaurantech.dtos.ClienteUpdateDTO;
import br.com.postech.challenge.restaurantech.dtos.LoginUsuarioDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.services.ClienteService;
import br.com.postech.challenge.restaurantech.services.UsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/v1/clientes")
@Tag(name = "Cliente", description = "Endpoints para operações de CRUD em clientes.")
public class ClienteController {
      
    private final ClienteService clienteService;
    private final UsuarioService usuarioService;

    public ClienteController(ClienteService clienteService, UsuarioService usuarioService) {
        this.clienteService = clienteService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> authenticateUser(@RequestBody LoginUsuarioDTO loginUserDto) {
        String token = usuarioService.authenticateUser(loginUserDto);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<ClienteGetDTO>> findAllClientes(
        @RequestParam() int page,
        @RequestParam() int size
    ) {

        List<ClienteGetDTO> clientes = this.clienteService.findAllClientes(page, size);

        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ClienteGetDTO>> findClienteById(
        @PathVariable() Long id
    ) {

        var cliente = this.clienteService.findClienteById(id);
        return ResponseEntity.ok(cliente);
    }

    @GetMapping("/busca/{name}")
    public ResponseEntity<List<ClienteGetDTO>> findClienteByName(
        @RequestParam() String name
    ) {

        var cliente = this.clienteService.findClienteByName(name);
        return ResponseEntity.ok(cliente);
    }

    @PostMapping()
    public ResponseEntity<Void> saveCliente(
        @Valid @RequestBody ClienteSaveDTO cliente
    ) {

        this.clienteService.saveCliente(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateCliente(
        @PathVariable() Long id,
        @Valid @RequestBody ClienteUpdateDTO cliente
    ) {

        this.clienteService.updateCliente(cliente, id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/senha/{id}")
    public ResponseEntity<Void> updatePassword(
        @PathVariable() Long id,
        @Valid @RequestBody PasswordDTO password
    ) {

        this.clienteService.updatePassword(password, id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(
        @PathVariable() Long id
    ) {

        this.clienteService.deleteCliente(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
