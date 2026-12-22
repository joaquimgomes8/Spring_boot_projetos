package com.project_test.Project.test.controller;
import java.util.List;

import com.project_test.Project.test.service.HtmlService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.project_test.Project.test.model.CalculadoraModel;
import com.project_test.Project.test.service.CalculadoraService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
@RequestMapping("/calculadora")
@CrossOrigin(origins = "*")
@Validated

public class CalculadoraController {

    private final CalculadoraService calculadoraService;
    private final HtmlService htmlService;

    private static final Logger logger =
            LoggerFactory.getLogger(CalculadoraController.class);


    public CalculadoraController(
            CalculadoraService calculadoraService,
            HtmlService htmlService) {

        this.calculadoraService = calculadoraService;
        this.htmlService = htmlService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    //Get
    @GetMapping("/findall")
    @ResponseBody
    public List<CalculadoraModel> findAll() {
        return calculadoraService.findAll();
    }

    // Post
    @PostMapping("/post")
    @ResponseBody
    public CalculadoraModel postMethodName(@RequestBody CalculadoraModel entity) {
        return calculadoraService.save(entity);
    }

    // Somar
    @GetMapping("/somar")
    @ResponseBody
    public Long somar(
            @RequestParam Long number_1,
            @RequestParam Long number_2){

        return calculadoraService.somar(number_1, number_2);
    }

    @GetMapping("/somar_dba/{id}")
    @ResponseBody
    public Long somar_dba(@PathVariable Long id) {
        return calculadoraService.somar_dba(id);
    }

    // Pegar input do HTML
    @PostMapping("/post_html")
    public String save(
            @RequestParam("number_1") Long number_1,
            @RequestParam("number_2") Long number_2) {

        try {
            htmlService.save(number_1, number_2);
            logger.info("Número salvo com sucesso: {} e {}", number_1, number_2);
            return "redirect:/calculadora/";

        } catch (Exception e) {
            logger.error("Erro ao salvar número: {} e {}", number_1, number_2, e);
            return "redirect:/calculadora/";
        }

    }

//fim
}
