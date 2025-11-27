package model;

public class Result {
    private String studentUsername;
    private int score;
    private double percentage;
    private boolean passed;

    public Result(String studentUsername, int score, double percentage, boolean passed) {
        this.studentUsername = studentUsername;
        this.score = score;
        this.percentage = percentage;
        this.passed = passed;
    }

    // Getters and setters
    public String getStudentUsername() { return studentUsername; }
    public void setStudentUsername(String studentUsername) { this.studentUsername = studentUsername; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }
    public boolean isPassed() { return passed; }
    public void setPassed(boolean passed) { this.passed = passed; }
}
