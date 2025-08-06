package com.example.Student.Management.System.Service;

import com.example.Student.Management.System.Dto.StudentDto;
import com.example.Student.Management.System.Entity.Course;
import com.example.Student.Management.System.Entity.Student;
import com.example.Student.Management.System.Repository.CourseRepository;
import com.example.Student.Management.System.Repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public StudentDto createStudent(StudentDto studentDto) {
        Student student = convertToEntity(studentDto);
        Student savedStudent = studentRepository.save(student);
        return convertToDto(savedStudent);
    }

    public boolean updateStudent(Long id, StudentDto studentDto) {
        Optional<Student> student = studentRepository.findById(id);
        if(student.isPresent()) {
            Student currentStudent = student.get();
            currentStudent.setName(studentDto.getName());
            currentStudent.setEmail(studentDto.getEmail());
            studentRepository.save(currentStudent);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private StudentDto convertToDto(Student student) {
        StudentDto dto = new StudentDto();
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourseIds(student.getCourses().stream()
                .map(Course::getId)
                .collect(Collectors.toSet()));
        return dto;
    }

    private Student convertToEntity(StudentDto dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return student;
    }
}
