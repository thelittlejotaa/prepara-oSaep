package com.senai.saep.farmaciazinha.models;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="historico")
public class Historico {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="historico")
    private int historicoId;

    @Column(name="vendedor")
    private String vendedor;

    @Column(name="data_hora")
    private LocalDate data;

    @OneToMany
    @JoinColumn(name = "medicamento_id")
    private Medicamento medicamento;

    public Historico() {
    }

    public Historico(LocalDate data, int historicoId, Medicamento medicamento, String vendedor) {
        this.data = data;
        this.historicoId = historicoId;
        this.medicamento = medicamento;
        this.vendedor = vendedor;
    }

    public int getHistoricoId() {
        return historicoId;
    }

    public void setHistoricoId(int historicoId) {
        this.historicoId = historicoId;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }
}
