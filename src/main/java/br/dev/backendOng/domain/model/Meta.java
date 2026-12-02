package br.dev.backendOng.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "meta")
public class Meta {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "quantidade")
    private double quantidade;
    
    @Column(name = "quantidade_arrecadada")
    private double quantidadeArrecadada;
    
    @ManyToOne
    @JoinColumn(name = "projeto_id", nullable = false)
    private Projeto projeto;

    public Meta() {
    }

    public Meta(UUID id, double quantidade, double quantidadeArrecadada) {
        this.id = id;
        this.quantidade = quantidade;
        this.quantidadeArrecadada = quantidadeArrecadada;
    }

    // Propriedade calculada dinamicamente (o @Transient avisa o Hibernate para não procurar esta coluna na BD)
    @Transient
    public double getPorcentagem() {
        if (quantidade == 0) {
            return 0.0;
        }
        return (quantidadeArrecadada / quantidade) * 100;
    }

    // Getters e Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }

    public double getQuantidadeArrecadada() {
        return quantidadeArrecadada;
    }

    public void setQuantidadeArrecadada(double quantidadeArrecadada) {
        this.quantidadeArrecadada = quantidadeArrecadada;
    }

    public Projeto getProjeto() {
        return projeto;
    }

    public void setProjeto(Projeto projeto) {
        this.projeto = projeto;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 59 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Meta other = (Meta) obj;
        return Objects.equals(this.id, other.id);
    }
}
