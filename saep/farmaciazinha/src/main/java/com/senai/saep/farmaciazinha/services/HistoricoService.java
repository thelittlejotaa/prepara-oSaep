package com.senai.saep.farmaciazinha.services;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.saep.farmaciazinha.models.Historico;
import com.senai.saep.farmaciazinha.repository.HistoricoRepository;

@Service
public class HistoricoService {
    @Autowired
    public HistoricoRepository HistoricoRepository;

    public Long count() {
        return HistoricoRepository.count();// o . expande oque esta dentro
    }
     public Historico salvar(Historico  Historico){
        return HistoricoRepository.save(Historico);
     }

     //public void delete(Integer id){
        //HistoricoRepository.deleteBy(id);
     //}
     public boolean delete(Integer id){
      Historico Historico = HistoricoRepository.findById(id).get();
      if(Historico!= null){
         HistoricoRepository.deleteById(id);
         return true;
      }
      return false;
   }

      public boolean update(Historico Historico) {
      HistoricoRepository.save(Historico);
      return true;
   }
      public Historico atualizar(Historico Historico, Integer id) {
      Historico e = buscar(id);
      if (e != null) {
         Historico.setHistoricoId(id);
         return HistoricoRepository.save(Historico);
      }
      return null;
   }
      public Historico buscar(Integer id){
      return HistoricoRepository.findById(id).get();
   }

   public List<Historico> Listar(){
      return HistoricoRepository.findAll();
   }
}

