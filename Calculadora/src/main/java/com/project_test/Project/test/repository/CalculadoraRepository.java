package com.project_test.Project.test.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project_test.Project.test.model.CalculadoraModel;

public interface CalculadoraRepository extends JpaRepository<CalculadoraModel, Long> {
 
}
