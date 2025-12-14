package srms;

import java.io.Serializable;

public abstract class Student implements ResultCalculator, Serializable {
    protected String name;
    protected String studentid;
    protected String program;
    protected Transcript tran;
    protected static int totalStudents = 0;

    public Student(String name, String studentid, String program) {
        this.name = name;
        this.studentid = studentid;
        this.program = program;
        this.tran = new Transcript();
        totalStudents++;
    }

    public String getName() {
        return name;
    }

    public String getStudentid() {
        return studentid;
    }

    public String getProgram() {
        return program;
    }

    public Transcript getTranscript() {
        return tran;
    }

    public void addCourse(Course course, double marksObtained) {
        this.tran.addResultEntry(new ResultEntry(course, marksObtained));
    }

    @Override
    public double calculateTotal() {
        return this.tran.getTotalMarks();
    }

    @Override
    public double calculatePercentage() {
        if (this.tran.getResults().isEmpty()) {
            return 0.0;
        }
        double totalMarks = 0.0;
        int totalCredits = 0;

        for (ResultEntry r : this.tran.getResults()) {
            int credits = r.getCourse().getCreditHours();
            totalMarks += r.getMarksObtained() * credits;
            totalCredits += credits;
        }

        return totalMarks / totalCredits;
    }

    @Override
    public String calculateGrade(){
        double percentage = calculatePercentage();
        if (percentage < PASS_MARKS){
            return "F";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else {
            return "D";
        }
    }

    public String displayResults() {
        return "Student ID: " + this.studentid + ", Name: " + this.name + ", Program: " + this.program +
               ", Total Marks: " + calculateTotal() + ", Percentage: " + String.format("%.2f", calculatePercentage()) +
               "%, Grade: " + calculateGrade();
    }

    @Override
    public String toString() {
        return studentid + " - " + name;
    }

}