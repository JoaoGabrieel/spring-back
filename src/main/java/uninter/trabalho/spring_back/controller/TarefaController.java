package uninter.trabalho.spring_back.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import uninter.trabalho.spring_back.model.Tarefa;
import uninter.trabalho.spring_back.service.TarefaService;

import java.util.List;

@RestController
public class TarefaController {
    @Autowired
    private TarefaService tarefaService;

    @RequestMapping(value = "/", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
    public Tarefa save(@RequestBody Tarefa tarefa){
        return tarefaService.save(tarefa);
    }

    @RequestMapping(value = "/", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Tarefa> findAll(){
        return tarefaService.findAll();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public Tarefa findById(@PathVariable("id") int id){
        return tarefaService.findById(id);
    }

    @RequestMapping(value = "/", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
    public Tarefa update(@RequestBody Tarefa tarefa){
        return tarefaService.update(tarefa);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void delete(@PathVariable("id") int id){
        tarefaService.delete(id);
    }


}
