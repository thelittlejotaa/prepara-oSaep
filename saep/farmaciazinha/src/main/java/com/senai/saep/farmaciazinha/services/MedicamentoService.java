package com.senai.saep.farmaciazinha.services;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.saep.farmaciazinha.models.Medicamento;
import com.senai.saep.farmaciazinha.repository.MedicamentoRepository;

@Service
public class MedicamentoService {
    @Autowired
    public MedicamentoRepository MedicamentoRepository;

    public Long count() {
        return MedicamentoRepository.count();// o . expande oque esta dentro
    }
     public Medicamento salvar(Medicamento  Medicamento){
        return MedicamentoRepository.save(Medicamento);
     }

     //public void delete(Integer id){
        //MedicamentoRepository.deleteBy(id);
     //}
     public boolean delete(Integer id){
      Medicamento Medicamento = MedicamentoRepository.findById(id).get();
      if(Medicamento!= null){
         MedicamentoRepository.deleteById(id);
         return true;
      }
      return false;
   }

      public boolean update(Medicamento Medicamento) {
      MedicamentoRepository.save(Medicamento);
      return true;
   }
      public Medicamento atualizar(Medicamento Medicamento, Integer id) {
      Medicamento e = buscar(id);
      if (e != null) {
         Medicamento.setMedicamentoId(id);
         return MedicamentoRepository.save(Medicamento);
      }
      return null;
   }
      public Medicamento buscar(Integer id){
      return MedicamentoRepository.findById(id).get();
   }

   public List<Medicamento> Listar(){
      return MedicamentoRepository.findAll();
   }
}

