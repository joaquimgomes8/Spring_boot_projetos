package com.example.demo.controller;

import com.example.demo.service.CalculadoraService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculadora")
@CrossOrigin(origins = "*")
@Validated
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService booksService) {
        this.calculadoraService = booksService;
    }

    @GetMapping("/index.html")
    public String home() {
        return "index";
    }

    @PostMapping("/somar_postman")
    public double somar(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.somar_postman(a, b);
    }

    @PostMapping("/somar_postman_dba")
    public double somar_postman(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.somar_postman_dba(a, b);
    }
    //http://localhost:8080/calculadora/somar_postman?a=10&b=20
}
