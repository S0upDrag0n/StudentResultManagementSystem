package srms;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ReportPanel extends JPanel {

    private DefaultTableModel tableModel;
    private RecordList<Student> studentList;

    public ReportPanel(RecordList<Student> studentList) {

        this.studentList = studentList;

        setLayout(new BorderLayout(10, 10));

        tableModel = new DefaultTableModel(new String[]{"Program", "Total Students", "Average GPA"}, 0);

        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadReport();
    }

    private void loadReport() {

        int sciCount = 0, artCount = 0, engCount = 0;
        double sciGpa = 0, artGpa = 0, engGpa = 0;

        for (Student s : studentList.getAll()) {

            double gpa = s.getTranscript().getGPA();

            switch (s.getProgram()) {
                case "Science":
                    sciCount++;
                    sciGpa += gpa;
                    break;
                case "Arts":
                    artCount++;
                    artGpa += gpa;
                    break;
                case "Engineering":
                    engCount++;
                    engGpa += gpa;
                    break;
            }
        }

        if (sciCount > 0) tableModel.addRow(new Object[]{"Science", sciCount, sciGpa / sciCount});

        if (artCount > 0) tableModel.addRow(new Object[]{"Arts", artCount, artGpa / artCount});

        if (engCount > 0) tableModel.addRow(new Object[]{"Engineering", engCount, engGpa / engCount});
    }
}

