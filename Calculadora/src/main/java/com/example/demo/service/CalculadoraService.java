package com.example.demo.service;

import com.example.demo.model.Calculadora;
import com.example.demo.repository.CalculadoraRepository;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

    private final CalculadoraRepository calculadoraRepository;

    public CalculadoraService(CalculadoraRepository calculadoraRepository) {
        this.calculadoraRepository = calculadoraRepository;
    }

    public double somar_postman(double a, double b) {
        return a + b;
    }

    public double somar_postman_dba(double a, double b) {

        double resultado = a + b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1(a);
        calculadora.setNumber_2(b);
        calculadora.setResultado(resultado);

        calculadoraRepository.save(calculadora);

        return resultado;
    }

}
