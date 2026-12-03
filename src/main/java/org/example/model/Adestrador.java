package org.example.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "adestrador")
public class Adestrador {
    @Id
    private String id;
    private String nome;
    private String idade;
    private String cidade;

    public Adestrador() {
    }

    public Adestrador(String nome, String cidade, String idade) {
        this.nome = nome;
        this.cidade = cidade;
        this.idade = idade;
    }

    public Adestrador(String id, String nome, String cidade, String idade) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}













