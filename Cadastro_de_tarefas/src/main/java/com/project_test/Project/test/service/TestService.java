package com.project_test.Project.test.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project_test.Project.test.model.TarefasModel;
import com.project_test.Project.test.repository.TarefasRepository;

@Service
public class TestService {

    private final TarefasRepository tarefasRepository;

    public TestService(TarefasRepository tarefasRepository) {
        this.tarefasRepository = tarefasRepository;
    }

    // Find all
    public List<TarefasModel> findAll() {
        return tarefasRepository.findAll();
    }

    // Post
    public TarefasModel save(TarefasModel model) {
        return tarefasRepository.save(model);
    }

    // Delete
    public boolean deletar(Long id) {
        if (!tarefasRepository.existsById(id)) {
            return false;
        }
        tarefasRepository.deleteById(id);
        return true;
    }

    //Atualizar
    public Optional<TarefasModel> atualizar(Long id, TarefasModel novosDados) {
        return tarefasRepository.findById(id).map(tarefa -> {
            tarefa.setTitle(novosDados.getTitle());
            tarefa.setCompleted(novosDados.isCompleted());
            return tarefasRepository.save(tarefa);
        });
    }


}