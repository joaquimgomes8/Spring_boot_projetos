package com.project_test.Project.test.controller;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project_test.Project.test.model.CalculadoraModel;
import com.project_test.Project.test.service.CalculadoraService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/calculadora")
@CrossOrigin(origins = "*")
@Validated
public class CalculadoraController {
    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @GetMapping("/findall")
    public List<CalculadoraModel> findAll() {
        return calculadoraService.findAll();
    }

    @PostMapping("/post")
    public CalculadoraModel postMethodName(@RequestBody CalculadoraModel entity) {
        return calculadoraService.save(entity);
    }
    
}
