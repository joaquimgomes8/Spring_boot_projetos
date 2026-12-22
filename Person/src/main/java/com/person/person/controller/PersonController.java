package com.person.person.controller;
import com.person.person.model.Person;
import com.person.person.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/person")
@CrossOrigin(origins = "*")
@Validated
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService){
        this.personService = personService;
    }

    private static final Logger logger =
            LoggerFactory.getLogger(PersonController.class);

    @GetMapping("/findall")
    public List<Person> findAll(){
        return personService.findall();
    }

    @GetMapping("/findbyid/{id}")
    public ResponseEntity<Person> findById(@PathVariable Long id){
        return ResponseEntity.ok(personService.findById(id));
    }

    @PostMapping("/post")
    public Person salvar(@RequestBody Person person){
        return personService.salvar(person);
    }

    @PostMapping("/postHtml")
    public Person salvar_html(@RequestBody Person person) {
        return personService.salvar_html(
                person.getName(),
                person.getEmail(),
                person.getPassword(),
                person.getDate_of_birth()
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        boolean deletado = personService.deletar(id);
        if(!deletado){
            return ResponseEntity.notFound().build();
        }
        logger.info("ID {} deletado com sucesso", id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<Person> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Person person) {

        Optional<Person> atualizado = personService.atualizar(id, person);

        if (atualizado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(atualizado.get());
    }



    //The end
}
