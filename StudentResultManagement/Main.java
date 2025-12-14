import java.util.*;

public class Main {
    public static void main(String[] args) {

    }
}
abstract class Student {
    protected String name;
    protected int studentid;
    protected String program;
    protected Transcript tran;
    protected static int totalStudents = 0;

    public Student(String name, int studentid, String program, Transcript tran) {
        this.name = name;
        this.studentid = studentid;
        this.program = program;
        this.tran = tran;
        totalStudents++;
    }

    public void addCourse(String courseName, int marks) {
        ResultEntry entry = new ResultEntry(courseName, marks);
        tran.addResultEntry(entry);
    };
    public double calculateGPA() {
        return tran.getGPA();
    };
    public abstract void displayResults();

    public String calculateGrade() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calculateGrade'");
    }
}
class ScienceStudent extends Student {
    public ScienceStudent(String name, int studentid, String program, Transcript tran) {
        super(name, studentid, program, tran);
    }

    @Override
    public void addCourse(String courseName, int marks) {
        super.addCourse(courseName, marks);
    }

    @Override
    public void calculateGPA() {
        // Implementation for calculating GPA for science student
    }

    @Override
    public void displayResults() {
        // Implementation for displaying results for science student
    }
}

class ArtsStudent extends Student {
    public ArtsStudent(String name, int studentid, String program, Transcript tran) {
        super(name, studentid, program, tran);
    }

    @Override
    public void addCourse(String courseName, int marks) {
        super.addCourse(courseName, marks);
    }

    @Override
    public double calculateGPA() {
        super
    }

    @Override
    public void displayResults() {
        // Implementation for displaying results for arts student
    }
}

class EngineeringStudent extends Student {
    public EngineeringStudent(String name, int studentid, String program, Transcript tran) {
        super(name, studentid, program, tran);
    }

    @Override
    public void addCourse(String courseName, int marks) {
        super.addCourse(courseName, marks);
        
    }

    @Override
    public void calculateGPA() {
        // Implementation for calculating GPA for engineering student
    }

    @Override
    public void displayResults() {
        // Implementation for displaying results for engineering student
    }
}
class Transcript {
    private List<ResultEntry> results = new ArrayList<>();
    public void addResultEntry(ResultEntry entry) {
        results.add(entry);
    }
    public double getGPA() {
        if (results.isEmpty()) return 0.0;

        double total = 0.0;
        for (ResultEntry entry : results) {
            total += entry.getMarks();
        }
        double avg = total / results.size();
        return avg/25;
    }
    public double getTotalMarks() {
        double sum = 0.0;
        for (ResultEntry entry : results) {
            sum += entry.getMarks();
        }
        return sum;
    }
}
class ResultEntry {
    private String courseName;
    private int marks;

    public ResultEntry(String courseName, int marks) {
        this.courseName = courseName;
        this.marks = marks;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMarks() {
        return marks;
    }
}