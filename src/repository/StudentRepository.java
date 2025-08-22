package repository;

import Db_Config.DB_Connection;
import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    // ======================
    // 🔗 SQL Query Constants
    // ======================
    private static final String INSERT_STUDENT =
            "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";

    private static final String SELECT_ALL_STUDENTS =
            "SELECT * FROM students";

    private static final String SELECT_STUDENT_BY_ID =
            "SELECT * FROM students WHERE id = ?";

    private static final String UPDATE_STUDENT =
            "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";

    private static final String DELETE_STUDENT =
            "DELETE FROM students WHERE id = ?";


    // ========================
    // 📌 Create: Save New Student
    // ========================
    public void save(Student student) {
        try (Connection conn = DB_Connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_STUDENT)) {

            stmt.setString(1, student.getName());
            stmt.setString(2, student.getEmail());
            stmt.setString(3, student.getCourse());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error inserting student: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // =========================
    // 📌 Read: Get All Students
    // =========================
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();

        try (Connection conn = DB_Connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_STUDENTS)) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course")
                );
                students.add(student);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
            e.printStackTrace();
        }

        return students;
    }

    // =========================
    // 📌 Read: Find by ID
    // =========================
    public Student findById(int id) {
        try (Connection conn = DB_Connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_STUDENT_BY_ID)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error fetching student by ID: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // =========================
    // ✏️ Update Student
    // =========================
    public void update(Student student) {
        try (Connection conn = DB_Connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_STUDENT)) {

            stmt.setString(1, student.getName());
            stmt.setString(2, student.getEmail());
            stmt.setString(3, student.getCourse());
            stmt.setInt(4, student.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // =========================
    // ❌ Delete Student by ID
    // =========================
    public void deleteById(int id) {
        try (Connection conn = DB_Connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_STUDENT)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
