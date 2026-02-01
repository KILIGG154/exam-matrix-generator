package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.TeacherDTO;
import com.kilig.sba_assignment.dto.request.TeacherRequest;
import com.kilig.sba_assignment.model.Teacher;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TeacherService {
    Map<String, Object> login(TeacherDTO req);
    Map<String, Object> addNewTeacher(TeacherRequest req);
    List<Teacher> findAll();
    Optional<Teacher> findByIdTeacher(int id);
    Teacher updateTeacher(TeacherRequest teacher, int id);
    Teacher save(Teacher teacher);
    Teacher deactivateTeacher(int id);
    Optional<Teacher> findByTeacherEmail ( String email );
    Teacher findByTeacherName( String name );

}
