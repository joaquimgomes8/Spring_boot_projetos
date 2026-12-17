package com.project_test.Project.test.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project_test.Project.test.model.TarefasModel;
import com.project_test.Project.test.service.TestService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/tarefas")
@RestController
@CrossOrigin(origins = "*")
@Validated

public class TarefasController {

    private final TestService service;

    public TarefasController(TestService service) {
        this.service = service;
    }

    @GetMapping("/findall")
    public List<TarefasModel> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefasModel> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/completed/{completed}")
    public List<TarefasModel> findByCompleted(@PathVariable Boolean completed) {
        return service.findByCompleted(completed);
    }

    @PostMapping("/post")
    public TarefasModel postMethodName(@RequestBody TarefasModel entity) {        
        return service.save(entity);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = service.deletar(id);
        if (!deletado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<TarefasModel> atualizar(
         @PathVariable Long id,
        @Validated @RequestBody TarefasModel tarefa) {
 
        Optional<TarefasModel> atualizado = service.atualizar(id, tarefa);
 
        if (atualizado.isEmpty()) {
            return ResponseEntity.notFound().build();   
        }
        return ResponseEntity.ok(atualizado.get());    
        }
}

