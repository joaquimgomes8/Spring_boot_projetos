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

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Soma");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double subtrair_postman(double a, double b) {
        return a - b;
    }

    public double sub_postman_dba(double a, double b) {
        double resultado = a - b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Subtracao");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double multiplicar_postman(double a, double b) {return a * b;}

    public double mult_postman_dba(double a, double b) {
        double resultado = a * b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Multiplicacao");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double dividir_postman(double a, double b) {return a / b;}

    public double dividir_postman_dba(double a, double b) {
        double resultado = a / b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Dividir");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double potencia_postman(double a, double b) {return Math.pow(a,b);}

    public double potencia_postman_dba(double a, double b) {
        double resultado = Math.pow(a,b);

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Potencia");

        calculadoraRepository.save(calculadora);

        return resultado;
    }
}
