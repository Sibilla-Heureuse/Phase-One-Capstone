import java.util.*;
public class Main {
    public static void main(String[] args) {
        UniversityManager manager = new UniversityManager();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        try {
            List<Student> loaded = FileManager.loadStudents();
            loaded.forEach(manager::registerStudent);
            System.out.println("Data loaded successfully!");
        } catch (Exception e) {
            System.out.println("No saved data found, starting fresh.");  //whenever we there's no data there ok!1
        }

        while(running){
            System.out.println(" 1. Register student \n 2. Create and Enroll in course \n 3. View student's records \n 4. Update student's grades \n 5. Dean's List \n 6. Save and Exit ");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Dept: ");
                    String dept = sc.nextLine();
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    UndergraduateStudent student = new UndergraduateStudent(name, "", id, dept);
                    manager .registerStudent(student);
                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.println("course Title");
                    String title = sc.nextLine();
                    System.out.println("Credits: ");
                    int credits = sc.nextInt();
                    sc.nextLine();

                    Course course = new Course(title, credits);
                    manager.createCourse(course);

                    System.out.println("Please enter the studentID to be enrolled");
                    String studentId =sc.nextLine();

                    Student sToEnroll = manager.getStudentByID(studentId);
                    if (sToEnroll != null) {
                        try {
                            manager .enrollStudentInCourse(sToEnroll, course);
                            System.out.println("Student enrolled successfully!");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String viewId = sc.nextLine();
                    Student studentToView = manager.getStudentByID(viewId);
                    if (studentToView != null) {
                        studentToView.displayInfo();
                        System.out.println("Courses enrolled:");
                        studentToView.getCourses().forEach((c, grade) ->
                                System.out.println("- " + c.getTitle() + " | Grade: " + grade)
                        );
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;


                case 4:
                    System.out.print("Enter Student ID: ");
                    String gradeStudentId = sc.nextLine();
                    Student gradeStudent = manager.getStudentByID(gradeStudentId);

                    if (gradeStudent == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    if (gradeStudent.getCourses().isEmpty()) {
                        System.out.println("This student is not enrolled in any course.");
                        break;
                    }

                    System.out.println("Courses enrolled:");
                    List<Course> enrolledCourses = new ArrayList<>(gradeStudent.getCourses().keySet());
                    for (int i = 0; i < enrolledCourses.size(); i++) {
                        System.out.println((i + 1) + ". " + enrolledCourses.get(i).getTitle());
                    }

                    System.out.print("Select course number: ");
                    int courseChoice = sc.nextInt();
                    sc.nextLine();

                    if (courseChoice < 1 || courseChoice > enrolledCourses.size()) {
                        System.out.println("Invalid course selection.");
                        break;
                    }

                    Course selectedCourse = enrolledCourses.get(courseChoice - 1);

                    System.out.print("Enter grade (0.0 - 4.0): ");
                    double grade = sc.nextDouble();
                    sc.nextLine();

                    if (grade < 0.0 || grade > 4.0) {
                        System.out.println("Invalid grade. Must be between 0.0 and 4.0.");
                        break;
                    }

                    manager.assignGrade(gradeStudent, selectedCourse, grade);
                    System.out.println("Grade assigned successfully! Updated GPA: " + gradeStudent.getGPA());
                    break;

                case 5:
                    System.out.println("........ Dean's List with (GPA > 3.5) ...........");
                    manager.getStudents().stream()
                            .filter(st -> st.getGPA() > 3.5)
                            .forEach(st -> System.out.println(st.getName() + " | GPA: " + st.getGPA()));
                    break;

                case 6:
                    try {
                        FileManager.saveStudents(manager.getStudents());
                        System.out.println("Data saved successfully! Exiting...");
                    } catch(Exception e) {
                        System.out.println("Error while saving the student,try again : " + e.getMessage());
                    }
                    running = false;  // this might be new with my experience , get back on this
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");


            }
        }
        sc.close();

    }
}