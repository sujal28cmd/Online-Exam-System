package ui;

import model.Exam;
import model.Question;
import model.User;
import service.ExamService;
import model.Result;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ExamFrame extends JFrame {
    private Exam exam;
    private User student;
    private int currentIndex = 0;
    private ButtonGroup optionGroup;
    private JButton nextButton, prevButton, submitButton;
    private JPanel questionPanel;

    public ExamFrame(Exam exam, User student) {
        this.exam = exam;
        this.student = student;
        setTitle("Exam");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        questionPanel = new JPanel();
        add(questionPanel, BorderLayout.CENTER);

        JPanel navPanel = new JPanel();
        prevButton = new JButton("Previous");
        prevButton.addActionListener(e -> showQuestion(currentIndex - 1));
        navPanel.add(prevButton);

        nextButton = new JButton("Next");
        nextButton.addActionListener(e -> showQuestion(currentIndex + 1));
        navPanel.add(nextButton);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> submitExam());
        navPanel.add(submitButton);

        add(navPanel, BorderLayout.SOUTH);
        showQuestion(0);
        setVisible(true);
    }

    private void showQuestion(int index) {
        if (index < 0 || index >= exam.getQuestions().size()) return;
        currentIndex = index;
        questionPanel.removeAll();
        Question q = exam.getQuestions().get(index);
        questionPanel.add(new JLabel(q.getQuestionText()));

        optionGroup = new ButtonGroup();
        for (int i = 0; i < q.getOptions().length; i++) {
            JRadioButton rb = new JRadioButton(q.getOptions()[i]);
            rb.setActionCommand(String.valueOf(i));
            optionGroup.add(rb);
            questionPanel.add(rb);
        }
        questionPanel.revalidate();
        questionPanel.repaint();
    }

    private void submitExam() {
        // Save answers
        for (int i = 0; i < exam.getQuestions().size(); i++) {
            Question q = exam.getQuestions().get(i);
            // In a real app, track selections; here, assume last selected
        }
        ExamService examService = new ExamService();
        Result result = examService.evaluateExam(exam, student.getUsername());
        new ResultFrame(result);
        dispose();
    }
}