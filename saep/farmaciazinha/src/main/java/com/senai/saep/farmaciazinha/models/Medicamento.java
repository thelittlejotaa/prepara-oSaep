package com.senai.saep.farmaciazinha.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="medicamento")
public class Medicamento {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="medicamento")
    private int medicamentoId;
    @Column(name="lote")
    private int lote;
    @Column(name="validade")
    private LocalDate validade;
    @Column(name="condicao")
    private String condicao;
    @Column(name="variacao")
    private String variacao;
    @Column(name="preco")
    private Double preco;
    @Column(name="nome")
    private String nome;

    @OneToOne
    @JoinColumn(name = "alerta_id")
    private Alerta alerta;

    @OneToMany
    @JoinColumn(name = "historico_id")
    private Historico hitorico;

    public Medicamento() {
    }

    public Medicamento(Alerta alerta, String condicao, Historico hitorico, int lote, int medicamentoId, String nome, Double preco, LocalDate validade, String variacao) {
        this.alerta = alerta;
        this.condicao = condicao;
        this.hitorico = hitorico;
        this.lote = lote;
        this.medicamentoId = medicamentoId;
        this.nome = nome;
        this.preco = preco;
        this.validade = validade;
        this.variacao = variacao;
    }

    public int getMedicamentoId() {
        return medicamentoId;
    }

    public void setMedicamentoId(int medicamentoId) {
        this.medicamentoId = medicamentoId;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public String getCondicao() {
        return condicao;
    }

    public void setCondicao(String condicao) {
        this.condicao = condicao;
    }

    public String getVariacao() {
        return variacao;
    }

    public void setVariacao(String variacao) {
        this.variacao = variacao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Alerta getAlerta() {
        return alerta;
    }

    public void setAlerta(Alerta alerta) {
        this.alerta = alerta;
    }

    public Historico getHitorico() {
        return hitorico;
    }

    public void setHitorico(Historico hitorico) {
        this.hitorico = hitorico;
    }



}
