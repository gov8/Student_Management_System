package StudentManagement;

import java.sql.*;
import java.util.Scanner;

public class StudentSystem {

    static final String URL = "jdbc:mysql://localhost:3306/studentmanagement";
    static final String USER = "root";
    static final String PASSWORD = "0612";

    static Scanner sc = new Scanner(System.in);

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("❌ DB Connection Failed");
            e.printStackTrace();
            return null;
        }
    }

    // LOGIN
    public static String login(String username, String password) {
        try {
            Connection conn = getConnection();
            String sql = "SELECT role FROM users WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("role");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // FIRST LOGIN CHECK
    public static boolean isFirstLogin(String username) {
        try {
            Connection conn = getConnection();
            String sql = "SELECT first_login FROM users WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getBoolean("first_login");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // CHANGE PASSWORD
    public static void changePassword(String username) {
        try {
            Connection conn = getConnection();

            System.out.print("Enter New Password: ");
            String newPass = sc.next();

            String sql = "UPDATE users SET password=?, first_login=FALSE WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, newPass);
            ps.setString(2, username);

            ps.executeUpdate();

            System.out.println("✅ Password Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET STUDENT ID
    public static int getStudentId(String username) {
        try {
            Connection conn = getConnection();

            String sql = "SELECT student_id FROM student_login_map sl " +
                         "JOIN users u ON sl.user_id=u.user_id WHERE u.username=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt("student_id");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    // ADD STUDENT + AUTO LOGIN
    public static void addStudent(String name, String phone, String email, String address) {
        try {
            Connection conn = getConnection();

            String sql1 = "INSERT INTO students(name,phone,email,address) VALUES(?,?,?,?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);

            ps1.setString(1, name);
            ps1.setString(2, phone);
            ps1.setString(3, email);
            ps1.setString(4, address);
            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            int studentId = 0;
            if (rs.next()) studentId = rs.getInt(1);

            String sql2 = "INSERT INTO users(username,password,role,first_login) VALUES(?,?,?,TRUE)";
            PreparedStatement ps2 = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS);

            ps2.setString(1, phone);
            ps2.setString(2, name);
            ps2.setString(3, "student");
            ps2.executeUpdate();

            ResultSet rs2 = ps2.getGeneratedKeys();
            int userId = 0;
            if (rs2.next()) userId = rs2.getInt(1);

            String sql3 = "INSERT INTO student_login_map(user_id,student_id) VALUES(?,?)";
            PreparedStatement ps3 = conn.prepareStatement(sql3);

            ps3.setInt(1, userId);
            ps3.setInt(2, studentId);
            ps3.executeUpdate();

            System.out.println("✅ Student Added");
            System.out.println("Username: " + phone);
            System.out.println("Password: " + name);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW
    public static void viewStudents() {
        try {
            Connection conn = getConnection();
            if (conn == null) return;

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\n===== STUDENT LIST =====");
            System.out.println("ID | Name | Phone | Email");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("phone") + " | " +
                    rs.getString("email")
                );
            }

            if (!found) {
                System.out.println("No students found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateMarks(int id, String subject, int marks) {
        try {
            Connection conn = getConnection();

            String sql = "INSERT INTO marks(student_id,subject,marks) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, subject);
            ps.setInt(3, marks);

            ps.executeUpdate();
            System.out.println("✅ Marks Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(int id) {
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE student_id=?");
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("✅ Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void searchStudent(int id) {
        try {
            Connection conn = getConnection();
            if (conn == null) return;

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM students WHERE student_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n===== STUDENT FOUND =====");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
            } else {
                System.out.println("❌ Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewDetails(int id) {
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM students WHERE student_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getString("name"));
                System.out.println(rs.getString("phone"));
                System.out.println(rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewMarks(int id) {
        try {
            Connection conn = getConnection();
            if (conn == null) return;

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM marks WHERE student_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== MARKS =====");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(rs.getString("subject") + " : " + rs.getInt("marks"));
            }

            if (!found) {
                System.out.println("No marks available.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateDetails(int id, String phone, String email, String address) {
        try {
            Connection conn = getConnection();

            String sql = "UPDATE students SET phone=?, email=?, address=? WHERE student_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setString(2, email);
            ps.setString(3, address);
            ps.setInt(4, id);

            ps.executeUpdate();
            System.out.println("✅ Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}