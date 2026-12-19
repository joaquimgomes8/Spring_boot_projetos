package com.project_test.Project.test.controller;
import java.util.List;

import org.hibernate.validator.constraints.IpAddress;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.project_test.Project.test.model.CalculadoraModel;
import com.project_test.Project.test.service.CalculadoraService;


@RestController
@RequestMapping("/calculadora")
@CrossOrigin(origins = "*")
@Validated
public class CalculadoraController {
    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    //Get
    @GetMapping("/findall")
    public List<CalculadoraModel> findAll() {
        return calculadoraService.findAll();
    }

    // Post
    @PostMapping("/post")
    public CalculadoraModel postMethodName(@RequestBody CalculadoraModel entity) {
        return calculadoraService.save(entity);
    }

    // Somar
    @GetMapping("/somar")
    public Long somar(
            @RequestParam Long number_1,
            @RequestParam Long number_2){

        return calculadoraService.somar(number_1, number_2);
    }

    @GetMapping("/somar_dba/{id}")
    public Long somar_dba(@PathVariable Long id) {
        return calculadoraService.somar_dba(id);
    }



//fim
}
