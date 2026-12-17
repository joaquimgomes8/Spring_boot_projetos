package com.project_test.Project.test.controller;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project_test.Project.test.model.TarefasModel;
import com.project_test.Project.test.service.TestService;
import org.springframework.web.bind.annotation.PostMapping;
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

    @PostMapping("/post")
    public TarefasModel postMethodName(@RequestBody TarefasModel entity) {        
        return service.save(entity);
    }

    
}
