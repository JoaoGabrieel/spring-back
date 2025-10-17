package uninter.trabalho.spring_back.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import uninter.trabalho.spring_back.model.Tarefa;
import uninter.trabalho.spring_back.repository.TarefaRepository;

import java.util.List;

@Service
public class TarefaService {
    @Autowired
    TarefaRepository tarefaRepository;

    public Tarefa save(Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> findAll(){
        return tarefaRepository.findAll();

    };
    
    public Tarefa findById(int id){
     return tarefaRepository.findById(id).orElseThrow();

    }

    public Tarefa update(Tarefa tarefa){
        Tarefa entity = tarefaRepository.findById(tarefa.getId()).orElseThrow();
        entity.setNome(tarefa.getNome());
        entity.setData(tarefa.getData());
        entity.setResponsavel(tarefa.getResponsavel());
        tarefaRepository.save(tarefa);
        return tarefa;
    }

    public void delete(int id){
        Tarefa entity = tarefaRepository.findById(id).orElseThrow();
        tarefaRepository.deleteById(entity.getId());
    }

}
