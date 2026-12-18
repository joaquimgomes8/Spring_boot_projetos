package com.project_test.Project.test.controller;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project_test.Project.test.model.TestModel;
import com.project_test.Project.test.service.TestService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RequestMapping("/calculadora")
@RestController
@CrossOrigin(origins = "*")
@Validated
public class TestController {

    private final TestService service;

    public TestController(TestService service) {
        this.service = service;
    }

    @GetMapping("/findall")
    public List<TestModel> findAll(){
        return service.findAll();
    }

    @PostMapping("/post")
    public TestModel postMethodName(@RequestBody TestModel entity) {        
        return service.save(entity);
    }
}
