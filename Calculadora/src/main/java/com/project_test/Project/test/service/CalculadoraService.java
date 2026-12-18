package com.project_test.Project.test.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.project_test.Project.test.model.CalculadoraModel;
import com.project_test.Project.test.repository.CalculadoraRepository;

@Service
public class CalculadoraService {
    private final CalculadoraRepository calculadoraRepository;

    public CalculadoraService(CalculadoraRepository calculadoraRepository) {
        this.calculadoraRepository = calculadoraRepository;
    }

    public List<CalculadoraModel> findAll() {
        return calculadoraRepository.findAll();
    }

    public CalculadoraModel save(CalculadoraModel calculadoraModel) {
        return calculadoraRepository.save(calculadoraModel);
    }
}
