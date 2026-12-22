package com.project_test.Project.test.service;
import java.util.List;
import com.project_test.Project.test.controller.CalculadoraController;
import org.springframework.stereotype.Service;
import com.project_test.Project.test.model.CalculadoraModel;
import com.project_test.Project.test.repository.CalculadoraRepository;

@Service
public class HtmlService {
    private final CalculadoraRepository calculadoraRepository;

    public HtmlService(CalculadoraRepository calculadoraRepository) {
        this.calculadoraRepository = calculadoraRepository;
    }

    public CalculadoraModel save(Long number_1, Long number_2) {
        CalculadoraModel calculadoraModel = new CalculadoraModel();
        calculadoraModel.setNumber_1(number_1);
        calculadoraModel.setNumber_2(number_2);

        return calculadoraRepository.save(calculadoraModel);
    }
}