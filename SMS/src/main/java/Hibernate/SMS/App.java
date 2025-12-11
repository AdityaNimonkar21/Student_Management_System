package Hibernate.SMS;

import java.util.Scanner;

public class App {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Student Management System (console) - use MainFrame for GUI");
        while (true) {
            System.out.println("Press 1 -> Add Student");
            System.out.println("Press 2 -> Get Student");
            System.out.println("Press 3 -> Delete Student");
            System.out.println("Press 4 -> Update Student");
            System.out.println("Press other -> Exit");
            int ch = scanner.nextInt();
            switch (ch) {
            case 1:
                addStudent();
                break;
            case 2:
                getStudent();
                break;
            case 3:
                deleteStudent();
                break;
            case 4:
                updateStudent();
                break;
            default:
                System.out.println("Thanks For Using Student management System");
                scanner.close();
                return;
            }
        }
    }

    private static void addStudent() {
        System.out.println("Enter Student name, cgpa, gender, email");
        Student student = new Student(scanner.next(), scanner.nextInt(), scanner.next(), scanner.next());
        int id = StudentDAO.addStudent(student);
        System.out.println("Added student id: " + id);
    }

    private static void getStudent() {
        System.out.println("Enter Student id");
        int id = scanner.nextInt();
        Student obj = StudentDAO.getStudent(id);
        if (obj != null) {
            System.out.println(obj);
        } else {
            System.out.println("Student with id:" + id + " does not exist");
        }
    }

    private static void deleteStudent() {
        System.out.println("Enter Student id");
        int id = scanner.nextInt();
        boolean ok = StudentDAO.deleteStudent(id);
        if (ok) System.out.println("Deleted"); else System.out.println("Not found");
    }

    private static void updateStudent() {
        System.out.println("Enter Student id");
        int id = scanner.nextInt();
        Student obj = StudentDAO.getStudent(id);
        if (obj != null) {
            System.out.println("Enter new name, cgpa, gender and email");
            obj.setName(scanner.next());
            obj.setCgpa(scanner.nextInt());
            obj.setGender(scanner.next());
            obj.setEmail(scanner.next());
            boolean ok = StudentDAO.updateStudent(obj);
            System.out.println(ok ? "Updated" : "Update failed");
        } else {
            System.out.println("Student with id:" + id + " does not exist");
        }
    }

}