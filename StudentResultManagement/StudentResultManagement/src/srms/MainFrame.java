package srms;

import javax.swing.*;

public class MainFrame extends JFrame {

    private RecordList<Student> studentList;
    private DataStore<Student> studentStore;
    private RecordList<Course> courseList;
    private DataStore<Course> courseStore;


    public MainFrame() {

        studentStore = new DataStore<>();
        studentList = new RecordList<>();
        courseStore = new DataStore<>();
        courseList = new RecordList<>();

        courseList.getAll().addAll(courseStore.loadFromFile("courses.dat"));
        studentList.getAll().addAll(studentStore.loadFromFile("students.dat"));

        setTitle("Student Result Management System");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Students", new StudentPanel(studentList, studentStore));
        tabs.add("Courses", new CoursePanel(courseList, courseStore));
        tabs.add("Transcripts", new TranscriptPanel(studentList, courseList, studentStore));
        tabs.add("Reports", new ReportPanel(studentList));

        add(tabs);
        setVisible(true);

        
    }
}

