package srms;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CoursePanel extends JPanel {

    private JTextField codeField, titleField, creditField;
    private JTextField instructorNameField, instructorQualField;

    private JRadioButton scienceBtn, artsBtn, engineeringBtn;

    private DefaultTableModel tableModel;
    private JTable table;

    private RecordList<Course> courseList;
    private DataStore<Course> courseStore;

    public CoursePanel(RecordList<Course> courseList,
                       DataStore<Course> courseStore) {

        this.courseList = courseList;
        this.courseStore = courseStore;

        setLayout(new BorderLayout(10, 10));

        // ===== Form =====
        JPanel form = new JPanel(new GridLayout(9, 2, 5, 5));

        form.add(new JLabel("Course Code:"));
        codeField = new JTextField();
        form.add(codeField);

        form.add(new JLabel("Title:"));
        titleField = new JTextField();
        form.add(titleField);

        form.add(new JLabel("Credit Hours:"));
        creditField = new JTextField();
        form.add(creditField);

        form.add(new JLabel("Instructor Name:"));
        instructorNameField = new JTextField();
        form.add(instructorNameField);

        form.add(new JLabel("Instructor Qualification:"));
        instructorQualField = new JTextField();
        form.add(instructorQualField);

        form.add(new JLabel("Department:"));

        JPanel deptPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        scienceBtn = new JRadioButton("Science");
        artsBtn = new JRadioButton("Arts");
        engineeringBtn = new JRadioButton("Engineering");

        ButtonGroup group = new ButtonGroup();
        group.add(scienceBtn);
        group.add(artsBtn);
        group.add(engineeringBtn);

        deptPanel.add(scienceBtn);
        deptPanel.add(artsBtn);
        deptPanel.add(engineeringBtn);

        form.add(deptPanel);

        JButton addBtn = new JButton("Add Course");
        JButton deleteBtn = new JButton("Delete Course");

        form.add(addBtn);
        form.add(deleteBtn);

        add(form, BorderLayout.NORTH);

        // ===== Table =====
        tableModel = new DefaultTableModel(
                new String[]{"Code", "Title", "Credits", "Instructor", "Department"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addCourse());
        deleteBtn.addActionListener(e -> deleteCourse());

        loadCourses();
    }

    private void addCourse() {

        String code = codeField.getText();
        String title = titleField.getText();
        String creditText = creditField.getText();
        String instName = instructorNameField.getText();
        String instQual = instructorQualField.getText();

        if (code.isEmpty() || title.isEmpty() || creditText.isEmpty()
                || instName.isEmpty() || instQual.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All fields required");
            return;
        }

        String department;
        if (scienceBtn.isSelected()) {
            department = "Science";
        } else if (artsBtn.isSelected()) {
            department = "Arts";
        } else if (engineeringBtn.isSelected()) {
            department = "Engineering";
        } else {
            JOptionPane.showMessageDialog(this,
                    "Select a department");
            return;
        }

        int credits;
        try {
            credits = Integer.parseInt(creditText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Credit hours must be a number");
            return;
        }

        CourseInstructor instructor =
                new CourseInstructor(instName, instQual);

        Course course =
                new Course(code, title, credits, instructor, department);

        courseList.add(course);
        courseStore.saveToFile("courses.dat",
                courseList.getAll());

        tableModel.addRow(new Object[]{
                course.getCourseCode(),
                course.getTitle(),
                course.getCreditHours(),
                instructor.getName(),
                course.getDepartment()
        });

        codeField.setText("");
        titleField.setText("");
        creditField.setText("");
        instructorNameField.setText("");
        instructorQualField.setText("");
        scienceBtn.setSelected(false);
        artsBtn.setSelected(false);
        engineeringBtn.setSelected(false);
    }

    private void deleteCourse() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Select a course to delete");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this course?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        courseList.getAll().remove(row);
        courseStore.saveToFile("courses.dat",
                courseList.getAll());

        tableModel.removeRow(row);
    }

    private void loadCourses() {

        tableModel.setRowCount(0);

        for (Course c : courseList.getAll()) {
            tableModel.addRow(new Object[]{
                    c.getCourseCode(),
                    c.getTitle(),
                    c.getCreditHours(),
                    c.getInstructor().getName(),
                    c.getDepartment()
            });
        }
    }
}
