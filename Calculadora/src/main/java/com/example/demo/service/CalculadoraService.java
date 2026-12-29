package com.example.demo.service;

import com.example.demo.controller.CalculadoraController;
import com.example.demo.model.Calculadora;
import com.example.demo.model.Historico;
import com.example.demo.repository.CalculadoraRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class CalculadoraService {
    private static final Logger logger =
            LoggerFactory.getLogger(CalculadoraController.class);

    private final CalculadoraRepository calculadoraRepository;

    public CalculadoraService(CalculadoraRepository calculadoraRepository) {
        this.calculadoraRepository = calculadoraRepository;
    }

    // ------------------------------------------------------------------------------------

    public List<Historico> historico_ultimos() {

        Historico historico = new Historico();

        return historico.calculadoraRepository.findTop10ByOrderByIdDesc();   // minúsculo
    }



    // ----------------------------------------------------------------------------------

    public double somar(double a, double b) {
        return a + b;
    }

    public double somar_dba(double a, double b) {

        double resultado = a + b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Soma");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double subtrair_dba(double a, double b) {
        double resultado = a - b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Subtracao");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double multiplicar(double a, double b) {return a * b;}

    public double multiplicar_dba(double a, double b) {
        double resultado = a * b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Multiplicacao");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double dividir(double a, double b) {
        if (b <= 0) {
            throw new IllegalArgumentException("O denominador nao pode ser 0 ou menor!");
        }
        logger.info("Divisao realizada com sucesso!");
        return a / b;
    }

    public double dividir_dba(double a, double b) {
        double resultado = a / b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Dividir");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double potencia(double a, double b) {return Math.pow(a,b);}

    public double potencia_dba(double a, double b) {
        double resultado = Math.pow(a,b);

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Potencia");

        calculadoraRepository.save(calculadora);

        return resultado;
    }

    public double resto_divisao(double a, double b){
        return a % b;
    }

    public double resto_divisao_dba(double a, double b) {
        double resultado = a % b;

        Calculadora calculadora = new Calculadora();

        calculadora.setNumber_1((long) a);
        calculadora.setNumber_2((long) b);
        calculadora.setResultado((long) resultado);
        calculadora.setOperacao((String) "Resto da divisao");

        calculadoraRepository.save(calculadora);
        return resultado;
    }
}
