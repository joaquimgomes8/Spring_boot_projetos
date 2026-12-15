package com.project_test.Project.test;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {
    private final Repository repository;
    
    public Service(Repository repository) {
        this.repository = repository;
    }

    public List<Model> findAll() {
        return repository.findAll();
    }

    //Post
    public Model save(Model model) {
        return repository.save(model);
    }

}
