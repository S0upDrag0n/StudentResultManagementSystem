package srms;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ExportUtil {

    public static void exportTranscript(Student s, String fileName) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            bw.write("Student ID: " + s.getStudentid());
            bw.newLine();
            bw.write("Name: " + s.getName());
            bw.newLine();
            bw.write("Program: " + s.getProgram());
            bw.newLine();
            bw.newLine();

            bw.write("Course\tMarks");
            bw.newLine();

            for (ResultEntry r : s.getTranscript().getResults()) {
                bw.write(r.getCourse().getTitle() + "\t" + r.getMarksObtained());
                bw.newLine();
            }

            bw.newLine();
            bw.write("GPA: " + s.getTranscript().getGPA());
            bw.newLine();
            bw.write("Grade: " + s.calculateGrade());

        } catch (IOException e) {
            System.out.println("Export failed");
        }
    }
}

