package com.project_test.Project.test.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.project_test.Project.test.model.Calculadora;
import com.project_test.Project.test.repository.CalculadoraRepository;

@Service
public class CalculadoraService {
    private final CalculadoraRepository calculadoraRepository;

    public CalculadoraService(CalculadoraRepository calculadoraRepository) {
        this.calculadoraRepository = calculadoraRepository;
    }

    //Get
    public List<Calculadora> findAll() {
        return calculadoraRepository.findAll();
    }

    //Post
    public Calculadora save(Calculadora calculadora) {
        return calculadoraRepository.save(calculadora);
    }

    //Somar number_1 + number_2
    public Long somar(Long number_1, Long number_2){
        return number_1 + number_2;
    }

    //Somar com DBA
    public Long somar_dba(Long id){
        Calculadora calculadora = calculadoraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro nao encontrado no banco."));

        return calculadora.getNumber_1() + calculadora.getNumber_2();
    }
    // Fim
}
