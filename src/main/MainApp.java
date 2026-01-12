package main;

import dao.StudentDAO;
import model.Student;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    Student s = new Student();

                    System.out.print("Enter Name: ");
                    s.setName(sc.nextLine());

                    System.out.print("Enter Email: ");
                    s.setEmail(sc.nextLine());

                    System.out.print("Enter Department: ");
                    s.setDepartment(sc.nextLine());

                    System.out.print("Enter Age: ");
                    s.setAge(sc.nextInt());

                    dao.addStudent(s);
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Student us = new Student();

                    System.out.print("Enter New Name: ");
                    us.setName(sc.nextLine());

                    System.out.print("Enter New Email: ");
                    us.setEmail(sc.nextLine());

                    System.out.print("Enter New Department: ");
                    us.setDepartment(sc.nextLine());

                    System.out.print("Enter New Age: ");
                    us.setAge(sc.nextInt());

                    dao.updateStudent(id, us);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;

                case 5:
                    System.out.print("Enter name to search: ");
                    String name = sc.nextLine();
                    dao.searchStudent(name);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
