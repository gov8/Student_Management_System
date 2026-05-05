package StudentManagement;

import java.util.Scanner;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

        	System.out.println("\n=================================");
        	System.out.println(" STUDENT MANAGEMENT SYSTEM ");
        	System.out.println("=================================");
        	System.out.println("1. Teacher Login");
        	System.out.println("2. Student Login");
        	System.out.println("3. Exit");
        	System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Username: ");
                    String tUser = sc.next();
                    System.out.print("Password: ");
                    String tPass = sc.next();

                    if ("teacher".equals(StudentSystem.login(tUser, tPass))) {

                        while (true) {
                        	System.out.println("\n========= TEACHER MENU =========");
                        	System.out.println("1. Add Student");
                        	System.out.println("2. View Students");
                        	System.out.println("3. Update Marks");
                        	System.out.println("4. Delete Student");
                        	System.out.println("5. Search Student");
                        	System.out.println("6. Logout");
                        	System.out.print("Enter Choice: ");
                            int ch = sc.nextInt();

                            if (ch == 1) {
                                sc.nextLine();
                                System.out.print("Name: ");
                                String name = sc.nextLine();
                                System.out.print("Phone: ");
                                String phone = sc.next();
                                System.out.print("Email: ");
                                String email = sc.next();
                                sc.nextLine();
                                System.out.print("Address: ");
                                String addr = sc.nextLine();

                                StudentSystem.addStudent(name, phone, email, addr);
                            } else if (ch == 2) StudentSystem.viewStudents();
                            else if (ch == 3) {
                                System.out.print("ID: ");
                                int id = sc.nextInt();
                                System.out.print("Subject: ");
                                String sub = sc.next();
                                System.out.print("Marks: ");
                                int m = sc.nextInt();
                                StudentSystem.updateMarks(id, sub, m);
                            } else if (ch == 4) {
                                System.out.print("ID: ");
                                StudentSystem.deleteStudent(sc.nextInt());
                            } else if (ch == 5) {
                                System.out.print("ID: ");
                                StudentSystem.searchStudent(sc.nextInt());
                            } else break;
                        }

                    } else System.out.println("❌ Invalid");
                    break;

                case 2:
                    System.out.print("Username: ");
                    String sUser = sc.next();
                    System.out.print("Password: ");
                    String sPass = sc.next();

                    if ("student".equals(StudentSystem.login(sUser, sPass))) {

                        if (StudentSystem.isFirstLogin(sUser)) {
                            System.out.println("⚠ Change Password");
                            StudentSystem.changePassword(sUser);
                        }

                        int id = StudentSystem.getStudentId(sUser);

                        while (true) {
                        	System.out.println("\n========= STUDENT MENU =========");
                        	System.out.println("1. View Details");
                        	System.out.println("2. View Marks");
                        	System.out.println("3. Update Details");
                        	System.out.println("4. Logout");
                        	System.out.print("Enter Choice: ");
                            int ch = sc.nextInt();

                            if (ch == 1) StudentSystem.viewDetails(id);
                            else if (ch == 2) StudentSystem.viewMarks(id);
                            else if (ch == 3) {
                                System.out.print("Phone: ");
                                String phone = sc.next();
                                System.out.print("Email: ");
                                String email = sc.next();
                                sc.nextLine();
                                System.out.print("Address: ");
                                String addr = sc.nextLine();

                                StudentSystem.updateDetails(id, phone, email, addr);
                            } else break;
                        }

                    } else System.out.println("❌ Invalid");
                    break;

                case 3:
                    return;
            }
        }
    }
}