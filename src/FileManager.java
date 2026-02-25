import java.io.*;
import java.util.*;

public class FileManager {

    public static void saveStudents(List<Student> students) throws IOException {
        String path = System.getProperty("user.dir") + File.separator + "students.txt"; // return on this
        System.out.println("Saving to: " + path);  // I just wanted to track my path
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Student s : students) {
                writer.write(s.getStudentID() + ", " + s.getName() + ", " + s.getDepartment() + ", " + s.getGPA());
                writer.newLine();
            }
        }
    }

    public static List<Student> loadStudents() throws IOException {
        List<Student> students = new ArrayList<>();
        String path = System.getProperty("user.dir") + File.separator + "students.txt";// return on this too
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length >= 3) {
                    students.add(new UndergraduateStudent(parts[1], "", parts[0], parts[2]));
                }
            }
        }
        return students;
    }

}
