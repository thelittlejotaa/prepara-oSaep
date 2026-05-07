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

import com.senai.saep.farmaciazinha.models.Medicamento;
import com.senai.saep.farmaciazinha.services.MedicamentoService;

@RestController
@RequestMapping("/Medicamento")
public class MedicamentoController {

    @Autowired
    public MedicamentoService MedicamentoService;

    @GetMapping("/count")
    public Long count() {
        return MedicamentoService.count();
    }

    @PostMapping("/salvar")
    public Medicamento salvar(@RequestBody Medicamento Medicamento) {
        return MedicamentoService.salvar(Medicamento);
    }
    
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Integer id) {
        return ResponseEntity.ok("");
    }

    @DeleteMapping("/delete/{id}")
    public String deletar(@PathVariable Integer id) {
        boolean deletou = MedicamentoService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }
}
