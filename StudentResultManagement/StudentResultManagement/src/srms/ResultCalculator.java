package srms;

public interface ResultCalculator{
    static final double PASS_MARKS = 50.0;
    
    double calculateTotal();
    double calculatePercentage();
    String calculateGrade();
}