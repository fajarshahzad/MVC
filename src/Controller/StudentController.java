package Controller;

import model.Student;
import repository.StudentRepository;

import java.util.List;

public class StudentController {
    private final StudentRepository repository;

    public StudentController() {
        this.repository = new StudentRepository();
    }

    public void addStudent(String name, String email, String course) {
        Student student = new Student(name, email, course);
        repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
    public void updateStudent(Student student) {
        repository.update(student);
    }

    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    public Student getStudentById(int id) {
        return repository.findById(id);
    }

}
