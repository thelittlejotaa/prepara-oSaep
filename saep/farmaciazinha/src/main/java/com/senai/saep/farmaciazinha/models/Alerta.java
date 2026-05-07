package com.senai.saep.farmaciazinha.models;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="alerta")
public class Alerta {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="alerta")
    private int alertaId;

    @Column(name="tipo")
    private String tipoDeAlerta;

        @OneToOne
    @JoinColumn(name = "medicamento_id")
    private Medicamento medicamento;

    public Alerta() {
    }

    public Alerta(int alertaId, String tipoDeAlerta) {
        this.alertaId = alertaId;
        this.tipoDeAlerta = tipoDeAlerta;
    }

    public int getAlertaId() {
        return alertaId;
    }

    public void setAlertaId(int alertaId) {
        this.alertaId = alertaId;
    }

    public String getTipoDeAlerta() {
        return tipoDeAlerta;
    }

    public void setTipoDeAlerta(String tipoDeAlerta) {
        this.tipoDeAlerta = tipoDeAlerta;
    }
    

}
