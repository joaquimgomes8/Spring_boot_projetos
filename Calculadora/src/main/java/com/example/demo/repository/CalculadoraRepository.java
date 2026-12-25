package com.example.demo.repository;

import com.example.demo.model.Calculadora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalculadoraRepository extends JpaRepository<Calculadora, Long> {

}
