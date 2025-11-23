package spring_restapi_students.rye_rambu.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import spring_restapi_students.rye_rambu.entity.Student;
import spring_restapi_students.rye_rambu.repository.StudentRepository;


@Service
public class StudentService {
  private final StudentRepository repo;
  public StudentService(StudentRepository repo) { this.repo = repo; }

  public Student create(Student s) { return repo.save(s); }
  public List<Student> findAll() { return repo.findAll(); }
  public Optional<Student> findById(Long id) { return repo.findById(id); }
  public Student update(Long id, Student s) {
    s.setId(id);
    return repo.save(s);
  }
  public void delete(Long id) { repo.deleteById(id); }
}
