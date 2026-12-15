package com.project_test.Project.test;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {
    private final Repository repository;
    
    public Service(Repository repository) {
        this.repository = repository;
    }

    public List<Model> findAll() {
        return repository.findAll();
    }


}
