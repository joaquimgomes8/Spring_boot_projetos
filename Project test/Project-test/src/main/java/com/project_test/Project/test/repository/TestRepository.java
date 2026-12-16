package com.project_test.Project.test.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project_test.Project.test.model.TestModel;

@Repository
public interface TestRepository extends JpaRepository<TestModel, Long> {

}