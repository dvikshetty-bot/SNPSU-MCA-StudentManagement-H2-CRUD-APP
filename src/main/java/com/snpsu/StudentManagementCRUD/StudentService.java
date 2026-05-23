package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo = repo;
    }
    public List<Student> getAll(){
        return repo.findAll();
    }
    // fetch a student by his/her id
    public Student getById(Long id){
        return repo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    }
    public void save(Student student){
        repo.save(student);
    }
    // thus method will delete his/her id
    public void delete(Long id){
        repo.deleteById(id);
    }
}