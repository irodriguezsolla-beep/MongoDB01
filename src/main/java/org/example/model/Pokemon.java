package org.example.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "pokemon")
public class Pokemon {
    @Id
    private String id;
    private String nome;
    private List<String> tipo;
    private String nivel;
    private List<String>  habilidades;

    public Pokemon() {
    }

    public Pokemon(String nome, List<String> tipo, String nivel, List<String> habilidades) {
        this.nome = nome;
        this.tipo = tipo;
        this.nivel = nivel;
        this.habilidades = habilidades;
    }

    public Pokemon(String id, String nivel, List<String> habilidades, List<String> tipo, String nome) {
        this.id = id;
        this.nivel = nivel;
        this.habilidades = habilidades;
        this.tipo = tipo;
        this.nome = nome;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getTipo() {
        return tipo;
    }

    public void setTipo(List<String> tipo) {
        this.tipo = tipo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<String> habilidades) {
        this.habilidades = habilidades;
    }
}
