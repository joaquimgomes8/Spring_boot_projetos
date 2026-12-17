package com.project_test.Project.test.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project_test.Project.test.model.TarefasModel;

public interface TarefasRepository extends JpaRepository<TarefasModel, Long> {

}