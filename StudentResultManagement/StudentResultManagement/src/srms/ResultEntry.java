package srms;

import java.io.Serializable;

public class ResultEntry implements Serializable {
    private Course course;
    private double marksObtained;

    public ResultEntry(Course course, double marksObtained) {
        this.course = course;
        this.marksObtained = marksObtained;
    }
    public Course getCourse() {
        return course;
    }
    public double getMarksObtained() {
        return marksObtained;
    }
    public void setMarksObtained(double marksObtained) {
        this.marksObtained = marksObtained;
    }
    public void setCourse(Course course) {
        this.course = course;
    }    
}