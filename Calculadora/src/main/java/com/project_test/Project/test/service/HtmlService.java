package com.project_test.Project.test.service;
import org.springframework.stereotype.Service;
import com.project_test.Project.test.model.Calculadora;
import com.project_test.Project.test.repository.CalculadoraRepository;

@Service
public class HtmlService {
    private final CalculadoraRepository calculadoraRepository;

    public HtmlService(CalculadoraRepository calculadoraRepository) {
        this.calculadoraRepository = calculadoraRepository;
    }

    // HTML -> DBA
    public Calculadora save(Long number_1, Long number_2) {
        Calculadora calculadora = new Calculadora();
        calculadora.setNumber_1(number_1);
        calculadora.setNumber_2(number_2);

        return calculadoraRepository.save(calculadora);
    }
}