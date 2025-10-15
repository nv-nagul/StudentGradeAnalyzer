import java.util.ArrayList;

public class GradeManager {
    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public int[] getGradeCounts() {
        int[] counts = new int[5]; // A, B, C, D, F
        for (Student s : students) {
            switch (s.getGrade()) {
                case "A" -> counts[0]++;
                case "B" -> counts[1]++;
                case "C" -> counts[2]++;
                case "D" -> counts[3]++;
                case "F" -> counts[4]++;
            }
        }
        return counts;
    }
}