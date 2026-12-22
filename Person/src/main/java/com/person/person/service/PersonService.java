package com.person.person.service;

import com.person.person.model.Person;
import com.person.person.repository.PersonRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository){
        this.personRepository = personRepository;
    }

    //Findall
    public List<Person> findall(){
        return personRepository.findAll();
    }

    //Get for ID
    public Person findById(Long id){
        return personRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "ID nao encontrado: " + id
            ));
    }

    //Post simples JSON
    public Person salvar(Person person){
        return personRepository.save(person);
    }

    //Post HTML
    public Person salvar_html(String name, String email, Long password, LocalDate date_of_birth){
        Person person = new Person();

        person.setName(name);
        person.setEmail(email);
        person.setPassword(password);
        person.setDate_of_birth(date_of_birth);

        return personRepository.save(person);
    }

    //Delete for ID
    public boolean deletar(Long id){
        if (!personRepository.existsById(id)){
            return false;
        }
            personRepository.deleteById(id);
            return true;
    }

    public Optional<Person> atualizar(Long id, Person novosDados){
        return personRepository.findById(id).map(personAtual -> {
            personAtual.setPassword(novosDados.getPassword());
            personAtual.setEmail(novosDados.getEmail());
            personAtual.setName(novosDados.getName());
            return personRepository.save(personAtual);
        });
    }

    //The end
}
