package srms;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentPanel extends JPanel {

    private JTextField idField, nameField;
    private JRadioButton scienceBtn, artsBtn, engineeringBtn;

    private DefaultTableModel tableModel;
    private JTable table;

    private RecordList<Student> studentList;
    private DataStore<Student> studentStore;

    public StudentPanel(RecordList<Student> studentList,
                        DataStore<Student> studentStore) {

        this.studentList = studentList;
        this.studentStore = studentStore;

        setLayout(new BorderLayout(10, 10));

        // ===== Form Panel =====
        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));

        form.add(new JLabel("Student ID:"));
        idField = new JTextField();
        form.add(idField);

        form.add(new JLabel("Name:"));
        nameField = new JTextField();
        form.add(nameField);

        form.add(new JLabel("Program:"));

        JPanel programPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        scienceBtn = new JRadioButton("Science");
        artsBtn = new JRadioButton("Arts");
        engineeringBtn = new JRadioButton("Engineering");

        ButtonGroup group = new ButtonGroup();
        group.add(scienceBtn);
        group.add(artsBtn);
        group.add(engineeringBtn);

        programPanel.add(scienceBtn);
        programPanel.add(artsBtn);
        programPanel.add(engineeringBtn);

        form.add(programPanel);

        JButton addBtn = new JButton("Add Student");
        JButton deleteBtn = new JButton("Delete Student");
        JButton exportBtn = new JButton("Export Transcript");

        form.add(addBtn);
        form.add(deleteBtn);
        form.add(new JLabel());
        form.add(exportBtn);

        add(form, BorderLayout.NORTH);

        // ===== Table =====
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Program"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        exportBtn.addActionListener(e -> exportStudent());

        loadStudents();
    }

    private void addStudent() {

        String id = idField.getText();
        String name = nameField.getText();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "ID and Name required");
            return;
        }

        Student student;

        if (scienceBtn.isSelected()) {
            student = new ScienceStudent(name, id);
        } else if (artsBtn.isSelected()) {
            student = new ArtsStudent(name, id);
        } else if (engineeringBtn.isSelected()) {
            student = new EngineeringStudent(name, id);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Select a program");
            return;
        }

        studentList.add(student);
        studentStore.saveToFile("students.dat",
                studentList.getAll());

        tableModel.addRow(new Object[]{
                student.getStudentid(),
                student.getName(),
                student.getProgram()
        });

        idField.setText("");
        nameField.setText("");
        scienceBtn.setSelected(false);
        artsBtn.setSelected(false);
        engineeringBtn.setSelected(false);
    }

    private void deleteStudent() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Select a student to delete");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        studentList.getAll().remove(row);
        studentStore.saveToFile("students.dat",
                studentList.getAll());

        tableModel.removeRow(row);
    }

    private void loadStudents() {

        tableModel.setRowCount(0);

        for (Student s : studentList.getAll()) {
            tableModel.addRow(new Object[]{
                    s.getStudentid(),
                    s.getName(),
                    s.getProgram()
            });
        }
    }

    private void exportStudent() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Select a student first");
            return;
        }

        Student s = studentList.getAll().get(row);

        ExportUtil.exportTranscript(
                s,
                s.getStudentid() + "_transcript.txt"
        );

        JOptionPane.showMessageDialog(this,
                "Transcript exported successfully");
    }
}