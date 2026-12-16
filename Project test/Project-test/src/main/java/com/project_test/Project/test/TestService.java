package com.project_test.Project.test;
import java.util.List;
import org.springframework.stereotype.Service;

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
}