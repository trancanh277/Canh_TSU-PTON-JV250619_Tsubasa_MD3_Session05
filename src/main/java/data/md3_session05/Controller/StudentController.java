package data.md3_session05.Controller;

import data.md3_session05.Model.Student;
import data.md3_session05.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping
    public String listStudents(@RequestParam(required = false, name = "search") String search,
                               @RequestParam(required = false , name = "sort" , defaultValue = "ASC") String sort,
                               Model model) {
        List<Student> students = studentService.getAllStudent(search, sort);
        model.addAttribute("students", students);
        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        return "studentList";
    }
    @GetMapping("/add")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "addStudent";
    }
    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student , RedirectAttributes redirectAttributes) {
        boolean rs = studentService.addStudent(student);
        if (rs){
            redirectAttributes.addFlashAttribute("message", "Student added successfully");
        }else {
            redirectAttributes.addFlashAttribute("message", "Email already exists");
        }
        return "redirect:/student";
    }
    @GetMapping("/edit/{id}")
    public String showEditStudentForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        return "editStudent";
    }
    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable Long id, @ModelAttribute Student student , RedirectAttributes redirectAttributes) {
        student.setId(id);
        boolean rs = studentService.updateStudent( student);
        if (rs){
            redirectAttributes.addFlashAttribute("message", "Update added successfully");
        }else {
            redirectAttributes.addFlashAttribute("message", "Email already exists");
        }
        return "redirect:/student";

    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return "redirect:/student";
    }
}
