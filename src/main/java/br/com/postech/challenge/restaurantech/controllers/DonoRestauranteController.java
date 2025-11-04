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

import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteGetDTO;
import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteSaveDTO;
import br.com.postech.challenge.restaurantech.dtos.DonoRestauranteUpdateDTO;
import br.com.postech.challenge.restaurantech.dtos.LoginUsuarioDTO;
import br.com.postech.challenge.restaurantech.dtos.PasswordDTO;
import br.com.postech.challenge.restaurantech.services.DonoRestauranteService;
import br.com.postech.challenge.restaurantech.services.UsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/v1/donos")
@Tag(name = "Dono de Restaurante", description = "Endpoints para operações de CRUD em donos de restaurantes.")
public class DonoRestauranteController {
    
    private final DonoRestauranteService donoRestauranteService;
    private final UsuarioService usuarioService;

    public DonoRestauranteController(DonoRestauranteService donoRestauranteService, UsuarioService usuarioService) {
        this.donoRestauranteService = donoRestauranteService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> authenticateUser(@RequestBody LoginUsuarioDTO loginUserDto) {
        String token = usuarioService.authenticateUser(loginUserDto);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<DonoRestauranteGetDTO>> findAllDonosRestaurante(
        @RequestParam() int page,
        @RequestParam() int size
    ) {

        List<DonoRestauranteGetDTO> donoRestaurantes = this.donoRestauranteService.findAllDonosRestaurante(page, size);

        return ResponseEntity.ok(donoRestaurantes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<DonoRestauranteGetDTO>> findDonoRestauranteById(
        @PathVariable() Long id
    ) {

        var donoRestaurante = this.donoRestauranteService.findDonoRestauranteById(id);
        return ResponseEntity.ok(donoRestaurante);
    }

    @GetMapping("/busca/{name}")
    public ResponseEntity<List<DonoRestauranteGetDTO>> findDonoRestauranteByName(
        @RequestParam() String name
    ) {

        var donoRestaurante = this.donoRestauranteService.findDonoRestauranteByName(name);
        return ResponseEntity.ok(donoRestaurante);
    }

    @PostMapping()
    public ResponseEntity<Void> saveDonoRestaurante(
        @Valid @RequestBody DonoRestauranteSaveDTO donoRestaurante
    ) {

        this.donoRestauranteService.saveDonoRestaurante(donoRestaurante);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateDonoRestaurante(
        @PathVariable() Long id,
        @Valid @RequestBody DonoRestauranteUpdateDTO donoRestaurante
    ) {

        this.donoRestauranteService.updateDonoRestaurante(donoRestaurante, id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/senha/{id}")
    public ResponseEntity<Void> updatePassword(
        @PathVariable() Long id,
        @Valid @RequestBody PasswordDTO password
    ) {

        this.donoRestauranteService.updatePassword(password, id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDonoRestaurante(
        @PathVariable() Long id
    ) {

        this.donoRestauranteService.deleteDonoRestaurante(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
