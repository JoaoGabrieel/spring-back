package uninter.trabalho.spring_back.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "dataEntrega", nullable = false)
    private Date dataEntrega;

    @Column(name = "responsavel", nullable = false)
    private String responsavel;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getData() {
        return dataEntrega;
    }

    public void setData(Date data) {
        this.dataEntrega = data;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
}