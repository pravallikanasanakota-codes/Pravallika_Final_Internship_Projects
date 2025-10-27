package com.collegeadmission.app;

import java.util.Scanner;

import com.collegeadmission.dao.ApplicationDAO;
import com.collegeadmission.dao.CourseDAO;
import com.collegeadmission.dao.StudentDAO;
import com.collegeadmission.model.Appliaction;
import com.collegeadmission.model.Course;
import com.collegeadmission.model.Student;

public class CollegeAdmisssion {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        ApplicationDAO appDAO = new ApplicationDAO();

        System.out.println(" Welcome to Pravallika College Admission Management System ");

        int choice;
        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1️ Add Student");
            System.out.println("2️ View All Students");
            System.out.println("3️ Add Course");
            System.out.println("4️ View All Courses");
            System.out.println("5️ Add Application");
            System.out.println("6️ View All Applications");
            System.out.println("0️ Exit");
            System.out.print("Enter your choice (press Enter to exit): ");

            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println(" Exiting system... Goodbye!");
                break;
            }

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                
                    System.out.println("\nEnter Student Details:");
                    System.out.print("First Name: ");
                    sc.nextLine(); // clear buffer
                    String fname = sc.nextLine();

                    System.out.print("Last Name: ");
                    String lname = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("High School Percentage: ");
                    double hs = sc.nextDouble();

                    System.out.print("Entrance Score: ");
                    double es = sc.nextDouble();

                    Student s = new Student(fname, lname, email, hs, es);
                    new StudentDAO().addStudent(s);
                    break;

                case 2:
                    System.out.println("\n--- Student List ---");
                    studentDAO.getAllStudents().forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("\nEnter Course Details:");
                    System.out.print("Course Name: "); String cname = sc.nextLine();
                    System.out.print("Duration: "); String dur = sc.nextLine();
                    System.out.print("Seats: "); int seats = sc.nextInt(); sc.nextLine();
                    courseDAO.addCourse(new Course(cname, dur, seats));
                    break;

                case 4:
                    System.out.println("\n--- Course List ---");
                    courseDAO.getAllCourses().forEach(System.out::println);
                    break;

                case 5:
                    System.out.println("\nEnter Application Details:");
                    System.out.print("Student ID: "); int sid = sc.nextInt();
                    System.out.print("Course ID: "); int cid = sc.nextInt(); sc.nextLine();
                    System.out.print("Status (Pending/Approved/Rejected): "); String status = sc.nextLine();
                    appDAO.addApplication(new Appliaction(sid, cid, status));
                    break;

                case 6:
                    System.out.println("\n--- Applications List ---");
                    appDAO.getAllApplications().forEach(System.out::println);
                    break;

                case 0:
                    System.out.println(" Exiting system... Goodbye!");
                    return;

                default:
                    System.out.println(" Invalid option! Try again.");
            }
        } while (true);

        sc.close();
    }
}




	
	

	