import java.util.*;

public class Student extends Person {
    private String studentID;
    private double GPA;
    private String department;
    private Map<Course, Double> courses = new HashMap<>();// to track courses and their respective grades....done

    public Student(String name, String email, String studentID, String department ){
        super(name, email);
        this.studentID = studentID;
        this.department = department;
        this.GPA = 0.0;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getDepartment() {
        return department;
    }

    public double getGPA() {
        return GPA;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public Map <Course, Double> getCourses (){
        return courses;
    }

    public void calculateGPA() {
        if (courses.isEmpty()) return;  //new way, return on this so
        double total = 0.0;
        for (double grade : courses.values()) {
            total += grade;
        }
        this.GPA = total / courses.size();
    }

    @Override
    public void displayInfo(){
        System.out.println("Student: " + getName() + ", ID: " + studentID + ", Dept: " + department + ", GPA: " + GPA);

    }

}
