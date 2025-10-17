package uninter.trabalho.spring_back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uninter.trabalho.spring_back.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa,Integer> {
}
