package srms;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Transcript implements Serializable{
    private List<ResultEntry> results;

    public Transcript() {
        this.results = new ArrayList<>();
    }

    public void addResultEntry(ResultEntry r) {
        this.results.add(r);
    }

    public List<ResultEntry> getResults() {
        return results;
    }

    public void setResults(List<ResultEntry> results) {
        this.results = results;
    }

    public double getTotalMarks() {
        double total = 0.0;
        for (ResultEntry r : results) {
            total += r.getMarksObtained();
        }
        return total;
    }

    public double getGPA() {
        if (results.isEmpty()) {
            return 0.0;
        }

        double percentage = getTotalMarks() / results.size();
        if (percentage >= 90) {
            return 4.0;
        } else if (percentage >= 80) {
            return 3.5;
        } else if (percentage >= 70) {
            return 3.0;
        } else if (percentage >= 60) {
            return 2.5;
        } else if (percentage >= 50) {
            return 2.0;
        } else {
            return 0.0;
        }
    }
}
