package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Adestrador;
import org.example.model.Pokemon;
import org.example.repository.AdestradorRepository;
import org.example.repository.PokemonRepository;
import org.example.service.AdestradorService;
import org.example.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(RestExample.MAPPING)
public class RestExample {

    //Adestrador
    public static final String MAPPING = "/adestrador";

    @Autowired
    private AdestradorRepository adestradorRepository;

    @Autowired
    AdestradorService adestradorService;

    @Operation(summary = "Método que saúda")
    @PostMapping("/saudo")
    public String saudo() {
        return "Boas! parece que isto, contra todo pronostico, funciona";
    }


    @Operation(summary = "Crear un novo adestrador")
    @PostMapping("/adestrador")
    public Adestrador crearAdestrador(@RequestBody Adestrador adestrador) {
        return adestradorService.upsert(adestrador);
    }


    @Operation(summary = "Obter todos os adestrador")
    @GetMapping("/adestrador")
    public List<Adestrador> obterAdestrador() {
        return adestradorService.list();
    }

    @Operation(summary = "Obter adestrador por ID")
    @GetMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador>obterAdestradorPorId(@PathVariable String id) {
        Optional<Adestrador> adestrador = adestradorService.getById(id);
        return adestrador.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un adestrador")
    @PutMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> actualizarAdestrador(@PathVariable String id, @RequestBody Adestrador adestradorDetails) {
        Optional<Adestrador> adestradorOptional = adestradorService.getById(id);
        if (adestradorOptional.isPresent()) {
            Adestrador adestrador = adestradorOptional.get();
            adestrador.setNome(adestradorDetails.getNome());
            adestrador.setCidade(adestradorDetails.getCidade());
            adestrador.setIdade(adestradorDetails.getIdade());
            return ResponseEntity.ok(adestradorOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar unha p")
    @DeleteMapping("/persoa/{id}")
    public ResponseEntity<Void> eliminarPersoa(@PathVariable String id) {
       return adestradorService.Delete(id);
    }

    //Pokemon
    public static final String MAPPING2 = "/pokemon";

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    PokemonService pokemonService;

    @Operation(summary = "Método que saúda")
    @PostMapping("/salu2")
    public String saudo2() {
        return "Boas! parece que isto, contra todo pronostico, funciona";
    }


    @Operation(summary = "Crear un novo pokemon")
    @PostMapping("/pokemon")
    public Pokemon crearPokemon(@RequestBody Pokemon pokemon) {
        return pokemonService.upsert(pokemon);
    }


    @Operation(summary = "Obter todos os pokemon")
    @GetMapping("/pokemon")
    public List<Pokemon> obterPokemon() {
        return pokemonService.list();
    }

    @Operation(summary = "Obter pokemon por ID")
    @GetMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon>obterPokemonPorId(@PathVariable String id) {
        Optional<Pokemon> pokemon =pokemonService.getById(id);
        return pokemon.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un pokemon")
    @PutMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> actualizarPokemon(@PathVariable String id, @RequestBody Pokemon pokemonDetails) {
        Optional<Pokemon> pokemonOptional = pokemonService.getById(id);
        if (pokemonOptional.isPresent()) {
            Pokemon pokemon = pokemonOptional.get();
            pokemon.setNome(pokemonDetails.getNome());
            pokemon.setTipo(pokemonDetails.getTipo());
            pokemon.setNivel(pokemonDetails.getNivel());
            pokemon.setHabilidades(pokemonDetails.getHabilidades());
            return ResponseEntity.ok(pokemonOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar unha pokemon")
    @DeleteMapping("/pokemon/{id}")
    public ResponseEntity<Void> eliminarPokemon(@PathVariable String id) {
        return adestradorService.Delete(id);
    }

}
