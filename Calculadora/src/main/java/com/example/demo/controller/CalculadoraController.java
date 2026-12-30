package com.example.demo.controller;

import com.example.demo.model.Calculadora;
import com.example.demo.service.CalculadoraService;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/calculadora")
@CrossOrigin(origins = "*")
@Validated
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService booksService) {
        this.calculadoraService = booksService;
    }

    // QUERY REPOSITORY--------------------------------------------------------------------------------

    @GetMapping("/findresultado")
    public List<Calculadora> findResultado(){
        return calculadoraService.findResultado();
    }

    @GetMapping("/findoperacaoforid/{id}")
    public Optional<String> findOperacaoForId(@PathVariable Long id){
        return calculadoraService.findOperacaoForId(id);
    }

    @GetMapping("/findallquery")
    public List<Calculadora> findAllQuery(){
        return calculadoraService.findAllQuery();
    }

    @GetMapping("/findoperacaolike/buscar")
    public List<Calculadora> findOperacaoLike(@RequestParam String texto){
        return calculadoraService.findOperacaoLike(texto);
    }
    // --------------------------------------------------------------------------------

    @PostMapping("/somar")
    public double somar(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.somar(a, b);
    }

    @PostMapping("/somar_dba")
    public double somar_dba(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.somar_dba(a, b);
    }

    @PostMapping("/subtrair")
    public double subtrair(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.subtrair(a, b);
    }

    @PostMapping("/subtrair_dba")
    public double subtrair_dba(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.subtrair_dba(a, b);
    }

    @PostMapping("/multiplicar")
    public double multiplicar(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.multiplicar(a, b);
    }

    @PostMapping("/multiplicar_dba")
    public double multiplicar_dba(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.multiplicar_dba(a, b);
    }

    @PostMapping("/dividir")
    public double dividir(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.dividir(a, b);
    }

    @PostMapping("/dividir_dba")
    public double dividir_dba(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.dividir_dba(a, b);
    }

    @PostMapping("/potencia")
    public double potencia(@RequestParam double a, @RequestParam double b) {
        return calculadoraService.potencia(a, b);
    }

    @PostMapping("/potencia_dba")
    public double potencia_dba(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.potencia_dba(a, b);
    }

    @PostMapping("/resto_divisao")
    public double resto_divisao(@RequestParam double a, @RequestParam double b){
        return calculadoraService.resto_divisao(a,b);
    }

    @PostMapping("/resto_divisao_dba")
    public double resto_divisao_dba(
            @RequestParam double a,
            @RequestParam double b) {

        return calculadoraService.resto_divisao_dba(a,b);
    }




// The end Controller
}
