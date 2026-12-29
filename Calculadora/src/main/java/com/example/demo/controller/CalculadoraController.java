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

    @PostMapping("/somar")
    public double somar(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.somar_postman(a, b);
    }

    @PostMapping("/somar_dba")
    public double somar_postman(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.somar_postman_dba(a, b);
    }

    @PostMapping("/subtracao")
    public double subtrair(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.subtrair_postman(a, b);
    }

    @PostMapping("/subtracao_dba")
    public double subtrair_postman(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.sub_postman_dba(a, b);
    }

    @PostMapping("/multiplicar")
    public double multiplicar(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.multiplicar_postman(a, b);
    }

    @PostMapping("/mult_dba")
    public double multiplicar_postman(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.mult_postman_dba(a, b);
    }

    @PostMapping("/dividir")
    public double dividir(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.dividir_postman(a, b);
    }

    @PostMapping("/dividir_dba")
    public double dividir_postman(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.dividir_postman_dba(a, b);
    }

    @PostMapping("/potencia")
    public double potencia(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.potencia_postman(a, b);
    }

    @PostMapping("/potencia_dba")
    public double potencia_postman(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.potencia_postman_dba(a, b);
    }
}
