package data.md3_session05.Service;

import data.md3_session05.Model.Student;
import data.md3_session05.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
        public List<Student> getAllStudent(String search, String sort ){
            return studentRepository.getAllStudent( search, sort );
    }
    public boolean addStudent(Student student){
            return studentRepository.addStudent(student);
    }
    public boolean updateStudent(Student student) {
        return studentRepository.updateStudent(student);
    }

    public boolean deleteStudentById(Long id) {
        return studentRepository.deleteStudentById(id);
    }

    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }
}
