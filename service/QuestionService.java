package service;

import model.Question;
import util.FileUtil;
import java.util.List;
import java.util.ArrayList;

public class QuestionService {
    private static final String FILE_NAME = "questions.ser";

    public void addQuestion(Question question) {
        List<Question> questions = getAllQuestions();
        questions.add(question);
        FileUtil.saveToFile(questions, FILE_NAME);
    }

    public void updateQuestion(int index, Question updatedQuestion) {
        List<Question> questions = getAllQuestions();
        if (index >= 0 && index < questions.size()) {
            questions.set(index, updatedQuestion);
            FileUtil.saveToFile(questions, FILE_NAME);
        }
    }

    public void deleteQuestion(int index) {
        List<Question> questions = getAllQuestions();
        if (index >= 0 && index < questions.size()) {
            questions.remove(index);
            FileUtil.saveToFile(questions, FILE_NAME);
        }
    }

    public List<Question> getAllQuestions() {
        List<Question> questions = (List<Question>) FileUtil.loadFromFile(FILE_NAME);
        return questions != null ? questions : new ArrayList<>();
    }
}
