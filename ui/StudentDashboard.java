package ui;

import model.User;
import service.ExamService;
import model.Exam;
import javax.swing.*;
import java.awt.FlowLayout;  // Added this import for FlowLayout
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentDashboard extends JFrame {
    private User student;

    public StudentDashboard(User student) {
        this.student = student;
        setTitle("Student Dashboard");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton startExamButton = new JButton("Start Exam");
        startExamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ExamService examService = new ExamService();
                Exam exam = examService.createExam(5); // Load 5 questions
                new ExamFrame(exam, student);
                dispose();
            }
        });
        add(startExamButton);
        setVisible(true);
    }
}