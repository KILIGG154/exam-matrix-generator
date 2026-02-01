package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LevelRepository extends JpaRepository<Level, Integer> {
    Optional<Level> findLevelByLevelId(Integer levelId);
}
