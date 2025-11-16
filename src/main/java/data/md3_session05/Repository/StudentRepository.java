package data.md3_session05.Repository;

import data.md3_session05.Model.Student;
import data.md3_session05.Util.ConnectionDB;
import jdk.vm.ci.code.site.Call;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Repository
public class StudentRepository {
    public List<Student> getAllStudent(String search, String sort) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_all_student(?,?)}");
            callSt.setString(1, search);
            callSt.setString(2, sort);
            List<Student> student = new ArrayList<Student>();
            ResultSet rs = callSt.executeQuery();
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setBirthdate(rs.getDate("birthdate").toLocalDate());
                s.setAvgMark(rs.getDouble("avgmark"));
                student.add(s);

            }
            return student;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }

    public boolean addStudent(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call add_student(?,?,?,?)}");
            callSt.setString(1, student.getName());
            callSt.setString(2, student.getEmail());
            callSt.setDate(3, Date.valueOf(student.getBirthdate()));
            callSt.setDouble(4, student.getAvgMark());
            return callSt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;

    }

    public boolean updateStudent(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call update_student(?,?,?,?,?)}");
            callSt.setLong(1, student.getId());
            callSt.setString(2, student.getName());
            callSt.setString(3, student.getEmail());
            callSt.setDate(4, Date.valueOf(student.getBirthdate()));
            callSt.setDouble(5, student.getAvgMark());
            return callSt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStudentById(Long id) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call delete_student(?)}");
            callSt.setLong(1, id);
            return callSt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();

        }
        return false;
    }
    public Student getStudentById(Long id) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call get_student_by_id(?)}");
            callSt.setLong(1, id);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setBirthdate(rs.getDate("birthdate").toLocalDate());
                s.setAvgMark(rs.getDouble("avgmark"));
                return s;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}


