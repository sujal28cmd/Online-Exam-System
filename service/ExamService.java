package service;

import model.Exam;
import model.Question;
import model.Result;
import util.FileUtil;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ExamService {
    private static final String RESULTS_FILE = "results.ser";
    private static final double PASSING_PERCENTAGE = 50.0; // Configurable

    public Exam createExam(int numQuestions) {
        QuestionService questionService = new QuestionService();
        List<Question> allQuestions = questionService.getAllQuestions();
        Collections.shuffle(allQuestions); // Randomize
        List<Question> selected = allQuestions.subList(0, Math.min(numQuestions, allQuestions.size()));
        return new Exam(selected);
    }

    public Result evaluateExam(Exam exam, String studentUsername) {
        int score = exam.calculateScore();
        double percentage = exam.getPercentage();
        boolean passed = exam.isPassed(PASSING_PERCENTAGE);
        Result result = new Result(studentUsername, score, percentage, passed);
        saveResult(result);
        return result;
    }

    private void saveResult(Result result) {
        List<Result> results = (List<Result>) FileUtil.loadFromFile(RESULTS_FILE);
        if (results == null) results = new ArrayList<>();
        results.add(result);
        FileUtil.saveToFile(results, RESULTS_FILE);
    }
}