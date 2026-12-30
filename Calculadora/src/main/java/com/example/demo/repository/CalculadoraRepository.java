package com.example.demo.repository;

import com.example.demo.model.Calculadora;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CalculadoraRepository extends JpaRepository<Calculadora, Long> {

    //LIST
    @Query(value = "SELECT * FROM tb_calculadora WHERE resultado > 100 ORDER BY resultado DESC",
        nativeQuery = true)
    List<Calculadora> findResultado();

    // OPERADOR FOR ID
    @Query(value = "SELECT operacao FROM tb_calculadora WHERE id = :id",
        nativeQuery = true)
    Optional<String> findOperacaoForId(@Param("id") Long id);

    // FIN ALL
    @Query(value = "SELECT * FROM tb_calculadora",
        nativeQuery = true)
    List<Calculadora> findAllQuery();






    //The end
}
