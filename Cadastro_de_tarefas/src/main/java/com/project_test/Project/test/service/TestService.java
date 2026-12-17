package com.project_test.Project.test.service;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    // Find by ID
    public TarefasModel findById(Long id) {
        return tarefasRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Tarefa não encontrada. ID: " + id
            ));
    }
    //Buscar por string
    public List<TarefasModel> findByCompleted(Boolean completed) {
        return tarefasRepository.findByCompleted(completed);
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

    // Atualizar
    public Optional<TarefasModel> atualizar(Long id, TarefasModel novosDados) {
        return tarefasRepository.findById(id).map(tarefa -> {
            tarefa.setTitle(novosDados.getTitle()); //alterar para variavel
            tarefa.setDescription(novosDados.getDescription()); //alterar para variavel
            tarefa.setCompleted(novosDados.isCompleted()); //alterar para variavel

            return tarefasRepository.save(tarefa);
        });
    }



}