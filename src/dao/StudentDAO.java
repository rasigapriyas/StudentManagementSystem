package dao;

import db.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student s) {

        String sql = "INSERT INTO students (name, email, department, age) VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ DB not connected");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());

            ps.executeUpdate();
            System.out.println("✅ Student added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW STUDENTS
    public void viewStudents() {

        String sql = "SELECT * FROM students WHERE status='ACTIVE'";

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ DB not connected");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID | Name | Email | Dept | Age");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("department") + " | " +
                                rs.getInt("age")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE ALL DETAILS
    public void updateStudent(int id, Student s) {

        String sql = """
                UPDATE students
                SET name=?, email=?, department=?, age=?
                WHERE id=? AND status='ACTIVE'
                """;

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ DB not connected");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student updated successfully");
            } else {
                System.out.println("❌ Student not found or inactive");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SOFT DELETE
    public void deleteStudent(int id) {

        String sql = "UPDATE students SET status='INACTIVE' WHERE id=? AND status='ACTIVE'";

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ DB not connected");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student deleted (soft delete)");
            } else {
                System.out.println("❌ Student not found or already deleted");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔍 SEARCH STUDENT BY NAME
    public void searchStudent(String name) {

        String sql = "SELECT * FROM students WHERE name LIKE ? AND status='ACTIVE'";

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ DB not connected");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            System.out.println("\nID | Name | Email | Dept | Age");
            System.out.println("--------------------------------");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("department") + " | " +
                                rs.getInt("age")
                );
            }

            if (!found) {
                System.out.println("❌ No matching students found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
