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

import com.senai.saep.farmaciazinha.models.Historico;
import com.senai.saep.farmaciazinha.services.HistoricoService;

@RestController
@RequestMapping("/Historico")
public class HistoricoController {

    @Autowired
    public HistoricoService HistoricoService;

    @GetMapping("/count")
    public Long count() {
        return HistoricoService.count();
    }

    @PostMapping("/salvar")
    public Historico salvar(@RequestBody Historico Historico) {
        return HistoricoService.salvar(Historico);
    }
    
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Integer id) {
        return ResponseEntity.ok("");
    }

    @DeleteMapping("/delete/{id}")
    public String deletar(@PathVariable Integer id) {
        boolean deletou = HistoricoService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }
}
