package com.project_test.Project.test.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project_test.Project.test.model.TarefasModel;

@Repository
public interface TarefasRepository extends JpaRepository<TarefasModel, Long> {

}