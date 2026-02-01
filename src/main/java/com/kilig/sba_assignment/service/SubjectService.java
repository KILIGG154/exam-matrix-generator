package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.SubjectDTO;
import com.kilig.sba_assignment.model.Subject;
import java.util.List;
import java.util.Optional;

public interface SubjectService {
    List<Subject> findAll();
    Optional<Subject> findById(int id);
    Subject save(Subject subject);
    void deleteById(int id);
    Subject updateSubject(SubjectDTO subject, int id);
}

