package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.TeacherDTO;
import com.kilig.sba_assignment.dto.request.TeacherRequest;
import com.kilig.sba_assignment.exception.DuplicateEmailException;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.exception.ResourceNotFoundException;
import com.kilig.sba_assignment.model.AccountStatus;
import com.kilig.sba_assignment.model.Role;
import com.kilig.sba_assignment.model.Teacher;
import com.kilig.sba_assignment.repository.RoleRepository;
import com.kilig.sba_assignment.repository.TeacherRepository;
import com.kilig.sba_assignment.security.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {
    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public Map<String, Object> login(TeacherDTO req) {
        Teacher teacher = teacherRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(req.getPassword(), teacher.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String token = authenticationService.generateToken(teacher);

        return Map.of(
                "token", token,
                "teacher", teacher
        );
    }

    @Override
    public Map<String, Object> addNewTeacher(TeacherRequest req) {
        // Check if email exists
        Teacher existingTeacher = teacherRepository.findByEmail(req.getEmail()).orElse(null);
        if (existingTeacher != null) {
            throw new DuplicateEmailException("Email already exists");
        }

        // Get ROLE_TEACHER
        Role teacherRole = roleRepository.findByRoleName("TEACHER")
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        // Create new teacher with encrypted password
        Teacher newTeacher = new Teacher();
        newTeacher.setFirstName(req.getFirstName());
        newTeacher.setLastName(req.getLastName());
        newTeacher.setEmail(req.getEmail());
        newTeacher.setPassword(passwordEncoder.encode(req.getPassword()));
        newTeacher.setAccountStatus(AccountStatus.ACTIVE);
        newTeacher.setCreatedAt(LocalDateTime.now());
        newTeacher.setUpdatedAt(LocalDateTime.now());
        newTeacher.setRole(teacherRole); // Set the role

        Teacher savedTeacher = teacherRepository.save(newTeacher);

        // Generate token for the new teacher
        String token = authenticationService.generateToken(savedTeacher);

        // Return both teacher and token
        return Map.of(
                "token", token,
                "teacher", savedTeacher
        );
    }

    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    @Override
    public Optional<Teacher> findByIdTeacher(int id) {
        return teacherRepository.findById(id);
    }

    @Override
    public Teacher updateTeacher(TeacherRequest teacher, int id) {
        Teacher updatedTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));

        // Update teacher properties from request
        updatedTeacher.setFirstName(teacher.getFirstName());
        updatedTeacher.setLastName(teacher.getLastName());
        updatedTeacher.setEmail(teacher.getEmail());

        // Only update password if provided
        if (teacher.getPassword() != null && !teacher.getPassword().isEmpty()) {
            updatedTeacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
        }

        updatedTeacher.setUpdatedAt(LocalDateTime.now());

        return teacherRepository.save(updatedTeacher);
    }

    @Override
    public Teacher save(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher deactivateTeacher(int id) {
        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));
        existingTeacher.setAccountStatus(AccountStatus.INACTIVE);
        return teacherRepository.save(existingTeacher);

    }

    @Override
    public Optional<Teacher> findByTeacherEmail(String email) {

        return teacherRepository.findByEmail(email);
    }

    @Override
    public Teacher findByTeacherName(String name) {
        Optional<Teacher> teacher = teacherRepository.findByFirstName((name));
        Optional<Teacher> teacher1 = teacherRepository.findByLastName((name));
        if (teacher.isPresent() || teacher1.isPresent()) {
            return teacher.orElse(teacher1.get());
        }
        return null;
    }
}
