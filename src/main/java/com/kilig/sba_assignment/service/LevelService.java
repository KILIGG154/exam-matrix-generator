package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.model.Level;
import com.kilig.sba_assignment.dto.request.LevelDTO;
import java.util.List;
import java.util.Optional;

public interface LevelService {
    List<Level> findAll();
    Optional<Level> findById(int id);
    Level save(Level level);
    void deleteById(int id);
    Level updateLevel(LevelDTO level ,int id);
}

