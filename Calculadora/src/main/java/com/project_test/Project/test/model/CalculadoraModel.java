package com.project_test.Project.test.model;
//import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_calculadora")
public class CalculadoraModel{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    //@NotBlank(message = "Numero 1 é obrigatorio!")
    private Long number_1;
    //@NotBlank(message = "Numero 2 é obrigatorio!")
    private Long number_2;

    public CalculadoraModel(){

    }

    public Long getId() {
        return id;
    }

    public Long getNumber_1() {
        return number_1;
    }

    public Long getNumber_2() {
        return number_2;
    }

    public void setNumber_1(Long number_1) {
        this.number_1 = number_1;
    }

    public void setNumber_2(Long number_2) {
        this.number_2 = number_2;
    }
}