package srms;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RecordList<T> implements Serializable{

    private List<T> items;

    public RecordList() {
        items = new ArrayList<>();
    }
    public void add(T item) {
        items.add(item);
    }
    public List<T> getAll() {
        return items;
    }

    public boolean removeById(String id) {
        for (T item : items) {
            if (item instanceof Student) {
                Student student = (Student) item;
                if (student.getStudentid().equals(id)) {
                    items.remove(item);
                    return true;
                }
            }else if (item instanceof Course) {
                Course course = (Course) item;
                if (course.getCourseCode().equals(id)) {
                    items.remove(item);
                    return true;
                }
            }
        }
        return false;
    }

    public T findById(String id) {
        for (T item : items) {
            if (item instanceof Student && ((Student) item).getStudentid().equals(id)) {
                return item;
            } else if (item instanceof Course && ((Course) item).getCourseCode().equals(id)) {
                return item;
            }
        }
        return null;
    }
}
