import java.util.*;

public class UniversityManager {
    private List<Student> students = new ArrayList<>();
    private List<Course > courses = new ArrayList<>();

    public void registerStudent(Student s){
        students.add(s);
    }
    public void createCourse(Course c){
        courses.add(c);
    }

    public void enrollStudentInCourse(Student s, Course c)throws CourseFullException, StudentAlreadyEnrolledException {
        if(c.getRoaster().contains(s)){
            throw new StudentAlreadyEnrolledException("Student is already in" + c.getTitle());
        }

        if(c.getRoaster().size() >=50){
            throw new CourseFullException(c.getTitle() + "is full,try next");
        }
        c.addStudent(s);
        s.getCourses().put(c, 0.00);

    }

    public Student getStudentByID(String id) {
        for (Student s : students) {
            if (s.getStudentID().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null; // whenever the student is not there
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses; // remember to get back on this
    }

    public double averageGPAByDepartment(String depart){
        return students.stream()
                       .filter(s -> s.getDepartment().equalsIgnoreCase(depart))
                       .mapToDouble(Student::getGPA)
                       .average()
                       .orElse(0.0);

    }

    public Student topStudent(){
        return students.stream()
                       .max(Comparator.comparingDouble(Student::getGPA))
                       .orElse(null);
    }

    public void assignGrade(Student s, Course c, double grade) {
        if (s.getCourses().containsKey(c)) {
            s.getCourses().put(c, grade);
            s.calculateGPA();  // recalculate after every grade update
        } else {
            System.out.println("Student is not enrolled in this course.");
        }
    }


}
