package com.project_test.Project.test.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project_test.Project.test.model.TarefasModel;

public interface TarefasRepository extends JpaRepository<TarefasModel, Long> {
    List<TarefasModel> findByCompleted(Boolean completed);
}