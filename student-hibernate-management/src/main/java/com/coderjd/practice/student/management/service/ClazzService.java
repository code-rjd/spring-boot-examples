package com.coderjd.practice.student.management.service;

import com.coderjd.practice.student.management.model.Clazz;
import com.coderjd.practice.student.management.repository.ClazzRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClazzService {

    @Autowired
    private ClazzRepositoryImpl clazzRepository;

    public Clazz createClazz(Clazz clazz) {
        System.out.println("Inside service: " + clazz);
        return clazzRepository.save(clazz);
    }

//    public Student deleteStudent(int id) {
//        Student deletedStudent = studentRepository.deleteById(id);
//        System.out.println("Deleted student: " + deletedStudent);
//        return deletedStudent;
//    }
//
//    public Student retrieveStudent(int id) {
//        Optional<Student> retrievedStudent = studentRepository.findById(id);
//        if (retrievedStudent.isEmpty()) {
//            throw new StudentNotFoundException("student not found");
//        }
//        System.out.println("retrievedStudent : " + retrievedStudent);
//        return retrievedStudent.get();
//    }
//
//    public List<Student> retrieveStudents() {
//        return studentRepository.findAll();
//    }
}
