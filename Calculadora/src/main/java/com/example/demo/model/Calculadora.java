package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_calculadora")
public class Calculadora{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long number_1;
    private Long number_2;


    public Calculadora() {} // construtor vazio obrigatório (o JPA usa ele)

    public void setNumber_1(double a) {
        
    }

    public void setNumber_2(double b) {
        
    }

    public void setResultado(double resultado) {
        
    }
}
