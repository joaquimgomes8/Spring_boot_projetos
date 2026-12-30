package com.example.demo.repository;
import com.example.demo.model.Calculadora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CalculadoraRepository extends JpaRepository<Calculadora, Long> {

    //LIST OPERACAO
    @Query(value = "SELECT * FROM tb_calculadora WHERE resultado > 100 ORDER BY resultado DESC",
        nativeQuery = true)
    List<Calculadora> findResultado();

    // OPERADOR BY ID
    @Query(value = "SELECT operacao FROM tb_calculadora WHERE id = :id",
        nativeQuery = true)
    Optional<String> findOperacaoForId(@Param("id") Long id);

    // FIND ALL
    @Query(value = "SELECT * FROM tb_calculadora",
        nativeQuery = true)
    List<Calculadora> findAllQuery();

    // FIND BY LIKE
    @Query(value = "SELECT * FROM tb_calculadora WHERE LOWER(operacao) LIKE LOWER(CONCAT('%', :texto, '%'))",
            nativeQuery = true)
    List<Calculadora> findOperacaoLike(@Param("texto") String texto);





    //The end
}
