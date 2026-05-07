package com.senai.saep.farmaciazinha.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.saep.farmaciazinha.models.Alerta;
import com.senai.saep.farmaciazinha.services.AlertaService;

@RestController
@RequestMapping("/alerta")
public class AlertaController {

    @Autowired
    public AlertaService alertaService;

    @GetMapping("/count")
    public Long count() {
        return alertaService.count();
    }

    @PostMapping("/salvar")
    public Alerta salvar(@RequestBody Alerta alerta) {
        return alertaService.salvar(alerta);
    }
    
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Integer id) {
        return ResponseEntity.ok("");
    }

    @DeleteMapping("/delete/{id}")
    public String deletar(@PathVariable Integer id) {
        boolean deletou = alertaService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }
}
