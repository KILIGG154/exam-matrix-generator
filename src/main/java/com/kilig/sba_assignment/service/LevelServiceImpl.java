package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.LevelDTO;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.model.Level;
import com.kilig.sba_assignment.repository.LevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LevelServiceImpl implements LevelService {
    private final LevelRepository levelRepository;

    @Autowired
    public LevelServiceImpl(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    @Override
    public List<Level> findAll() {
        return levelRepository.findAll();
    }

    @Override
    public Optional<Level> findById(int id) {
        return levelRepository.findById(id);
    }

    @Override
    public Level save(Level level) {
        return levelRepository.save(level);
    }

    @Override
    public void deleteById(int id) {
        levelRepository.deleteById(id);
    }

    @Override
    public Level updateLevel(LevelDTO level, int id) {
        Level existingLevel = levelRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Level not found"));
        existingLevel.setLevelName(level.getLevelName());
        existingLevel.setDescription(level.getDescription());
        existingLevel.setDifficultyScore(level.getDifficultyScore());
       return levelRepository.save(existingLevel);
    }
}

