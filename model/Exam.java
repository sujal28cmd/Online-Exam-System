package model;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Exam {
    private List<Question> questions;
    private Map<Question, Integer> studentAnswers; // Question -> selected option index

    public Exam(List<Question> questions) {
        this.questions = questions;
        this.studentAnswers = new HashMap<>();
    }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
    public Map<Question, Integer> getStudentAnswers() { return studentAnswers; }
    public void setStudentAnswers(Map<Question, Integer> studentAnswers) { this.studentAnswers = studentAnswers; }

    public int calculateScore() {
        int score = 0;
        for (Question q : questions) {
            Integer answer = studentAnswers.get(q);
            if (answer != null && answer == q.getCorrectOptionIndex()) {
                score++;
            }
        }
        return score;
    }

    public double getPercentage() {
        return (double) calculateScore() / questions.size() * 100;
    }

    public boolean isPassed(double passingPercentage) {
        return getPercentage() >= passingPercentage;
    }
}