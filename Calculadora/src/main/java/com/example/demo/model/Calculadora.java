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
    private Long resultado;
    private String operacao;


    public Calculadora() {} // construtor vazio obrigatório (o JPA usa ele)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNumber_1() {
        return number_1;
    }

    public void setNumber_1(Long number_1) {
        this.number_1 = number_1;
    }

    public Long getNumber_2() {
        return number_2;
    }

    public void setNumber_2(Long number_2) {
        this.number_2 = number_2;
    }

    public Long getResultado() {
        return resultado;
    }

    public void setResultado(Long resultado) {
        this.resultado = resultado;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }
}
