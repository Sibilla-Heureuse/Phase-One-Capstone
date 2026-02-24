import java.util.ArrayList;
import java.util.List;

public class Course {
    private String title;
    private int credits;
    private List<Student > roaster = new ArrayList<>();// here we were trying to maintain a roaster.....done


    public Course(String title, int credits){
        this.title = title;
        this.credits = credits;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public List<Student> getRoaster() {
         return roaster;
    }

    public void addStudent(Student s){
        roaster.add(s);

    }
}
