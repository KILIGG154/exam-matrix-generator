package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.SubjectDTO;
import com.kilig.sba_assignment.model.Subject;
import com.kilig.sba_assignment.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SubjectServiceImpl implements SubjectService {


    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public Subject updateSubject(SubjectDTO subject, int id) {
        Optional<Subject> existingSubject = subjectRepository.findById(id);
        if (existingSubject.isPresent()) {
            Subject subjectToUpdate = existingSubject.get();
            subjectToUpdate.setSubjectName(subject.getSubjectName());
            subjectToUpdate.setSubjectCode(subject.getSubjectCode());
            subjectToUpdate.setUpdateAt(LocalDateTime.now());
            return subjectRepository.save(subjectToUpdate);
        }
        return null;
    }

    @Override
    public List<Subject> findAll() {
        return subjectRepository.findAll();
    }

    @Override
    public Optional<Subject> findById(int id) {
        return subjectRepository.findById(id);
    }

    @Override
    public Subject save(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Override
    public void deleteById(int id) {
        subjectRepository.deleteById(id);
    }
}

