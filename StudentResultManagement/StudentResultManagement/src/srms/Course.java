package srms;

import java.io.Serializable;

public class Course implements Serializable {
    private String courseCode;
    private String title;
    private int creditHours;
    private CourseInstructor instructor;
    private String department;

    public static int totalCourses = 0;

    public Course(String code, String title, int credits, CourseInstructor instructor, String department) {
    this.courseCode = code;
    this.title = title;
    this.creditHours = credits;
    this.instructor = instructor;
    this.department = department;
    totalCourses++;
    }


    public String getCourseCode() {
        return this.courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreditHours() {
        return this.creditHours;
    }

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    public CourseInstructor getInstructor() {
        return this.instructor;
    }

    public void setInstructor(CourseInstructor instructor) {
        this.instructor = instructor;
    }

    public String getDepartment() {
    return department;
    }

    public void setDepartment(String department) {
    this.department = department;
    }

    public String displayCourseDetails() {
        return "Course Code: " + this.courseCode + ", Title: " + this.title + ", Credit Hours: " + this.creditHours +
               ", Instructor: " + this.instructor.getName();
    }

    @Override
    public String toString() {
        return courseCode + " - " + title;
    }

}
