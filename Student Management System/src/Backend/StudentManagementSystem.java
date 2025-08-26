package Backend;

import java.util.Scanner;

public class StudentManagementSystem {
    static StudentManager studentManager = new StudentManager();

    public static void main(String[] args) {
        Mainenu();
    }

    public static void Mainenu() {
        int choice;
        Scanner input = new Scanner(System.in);

        do {
            System.out.println("===================================================");
            System.out.println("======    SIMPLE STUDENT MANAGEMENT SYSTEM   ======");
            System.out.println("===================================================");

            System.out.println("1. Add Backend.Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Backend.Student");
            System.out.println("4. Update Backend.Student");
            System.out.println("5. Delete Backend.Student");
            System.out.println("0. Exit Out of the System");

            System.out.print("Choose the option: ");
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addMenu();
                    break;
                case 2:
                    viewAllMenu();
                    break;
                case 3:
                    searchMenu();
                    break;
                case 4:
                    updateMenu();
                    break;
                case 5:
                    deleteMenu();
                    break;
                case 0:
                    System.out.println("Thank you for using our System");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        } while (choice != 0);
    }

    public static void addMenu() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String id = input.nextLine();
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter GPA: ");
        float grade = input.nextFloat();
        System.out.print("Enter Section: ");
        int section = input.nextInt();

        Student student = new Student(id, name, grade, section);

        if (studentManager.addStudent(student))
            System.out.println("Student added Successfully");
        else
            System.out.println("Adding Student Failed");
    }

    public static void viewAllMenu() {
        studentManager.viewAllStudent();
    }

    public static void searchMenu() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        Student student = studentManager.searchStudent(id);
        if (student != null) {
            System.out.println("Found: " + student);
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void updateMenu() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student ID to update: ");
        String id = input.nextLine();

        Student existing = studentManager.searchStudent(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = input.nextLine();
        System.out.print("Enter New GPA: ");
        float grade = input.nextFloat();
        System.out.print("Enter New Section: ");
        int section = input.nextInt();

        Student updatedStudent = new Student(id, name, grade, section);

        if (studentManager.updateStudent(id, updatedStudent))
            System.out.println("Student updated Successfully");
        else
            System.out.println("Updating Student Failed");
    }

    public static void deleteMenu() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        if (studentManager.deleteStudent(id))
            System.out.println("Student deleted Successfully");
        else
            System.out.println("Delete Failed. Student not found.");
    }

    public static void login(String username,String password){
        if (username.isEmpty()|| password.isEmpty())
            System.out.println("password and email must be filled");
        else {
            if(!username.isEmpty())
                autheticate(username,password);
            else
                registerUSer();

        }
    }

    private static void registerUSer() {
        System.out.println("===================================================");
        System.out.println("======  WELCOME TO STUDENT MANAGEMENT SYSTEM ======");
        System.out.println("===================================================");


        Scanner input = new Scanner(System.in);
        System.out.print("Enter username: ");
        String userName  = input.nextLine();
        System.out.print("Enter user Full Name: ");
        String fullName = input.nextLine();
        System.out.print("Enter your Role(Admin/Student): ");
        String role = input.nextLine();
        System.out.print("Enter your Password: ");
        String password = input.nextLine();
    }

    private static boolean autheticate(String username, String password) {
        if (username=="firaol" && password=="123456"){
            return true;
        }
        return false;
    }
}
