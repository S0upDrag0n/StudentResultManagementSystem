package srms;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TranscriptPanel extends JPanel {

    private JComboBox<Student> studentBox;
    private JComboBox<Course> courseBox;
    private JTextField marksField;

    private DefaultTableModel tableModel;
    private JTable table;

    private RecordList<Student> studentList;
    private RecordList<Course> courseList;
    private DataStore<Student> studentStore;

    public TranscriptPanel(RecordList<Student> studentList, RecordList<Course> courseList, DataStore<Student> studentStore) {

        this.studentList = studentList;
        this.courseList = courseList;
        this.studentStore = studentStore;

        setLayout(new BorderLayout(10, 10));

        // ===== Top Panel =====
        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));

        top.add(new JLabel("Student:"));
        studentBox = new JComboBox<>();
        top.add(studentBox);

        top.add(new JLabel("Course:"));
        courseBox = new JComboBox<>();
        top.add(courseBox);

        top.add(new JLabel("Marks:"));
        marksField = new JTextField();
        top.add(marksField);

        JButton addBtn = new JButton("Add Result");
        top.add(new JLabel());
        top.add(addBtn);

        add(top, BorderLayout.NORTH);

        // ===== Table =====
        tableModel = new DefaultTableModel(
                new String[]{"Course", "Marks"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== Listeners =====
        addBtn.addActionListener(e -> addResult());

        studentBox.addActionListener(e -> {
            loadCourses(); 
            loadTranscript();
        });

        loadStudents();
        loadCourses();
    }

    private void loadStudents() {
        studentBox.removeAllItems();
        for (Student s : studentList.getAll()) {
            studentBox.addItem(s);
        }
    }

    private void loadCourses() {
        courseBox.removeAllItems();
        
        Student student = (Student) studentBox.getSelectedItem();
        if (student == null) return;
        for (Course c : courseList.getAll()) {
            if (c.getDepartment().equalsIgnoreCase(student.getProgram())) {
                courseBox.addItem(c);
            }
        }
    }


    private void loadTranscript() {

        tableModel.setRowCount(0); // clear table

        Student student = (Student) studentBox.getSelectedItem();
        if (student == null) return;

        for (ResultEntry r : student.getTranscript().getResults()) {
            tableModel.addRow(new Object[]{r.getCourse().getTitle(), r.getMarksObtained()});
        }
    }

    private void addResult() {

        Student student = (Student) studentBox.getSelectedItem();
        Course course = (Course) courseBox.getSelectedItem();

        if (student == null || course == null) {
            JOptionPane.showMessageDialog(this,"Student and Course must be selected");
            return;
        }

        double marks;
        try {
            marks = Double.parseDouble(marksField.getText());
            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"Invalid marks");
            return;
        }

        student.addCourse(course, marks);
        studentStore.saveToFile("students.dat", studentList.getAll());

        loadTranscript(); // refresh table
        marksField.setText("");
    }
}
