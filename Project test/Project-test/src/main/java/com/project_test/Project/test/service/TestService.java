package com.project_test.Project.test.service;
import java.util.List;
import org.springframework.stereotype.Service;

import com.project_test.Project.test.model.TestModel;
import com.project_test.Project.test.repository.TestRepository;

@Service
public class TestService {

    private final TestRepository repository;

    public TestService(TestRepository repository) {
        this.repository = repository;
    }

    // Find all
    public List<TestModel> findAll() {
        return repository.findAll();
    }

    // Post
    public TestModel save(TestModel model) {
        return repository.save(model);
    }
}