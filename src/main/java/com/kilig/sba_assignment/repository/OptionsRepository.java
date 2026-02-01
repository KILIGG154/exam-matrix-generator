package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.Options;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OptionsRepository extends JpaRepository<Options, Integer> {
  Optional<Options> findByOptionId(Integer optionId);
}
