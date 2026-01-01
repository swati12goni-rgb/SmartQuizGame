package com.quiz.dao;

import com.quiz.model.DBConnection;
import com.quiz.model.Question;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuestionDAO {

    public int startQuiz(Scanner sc) {
        int score = 0;
        List<Question> questions = new ArrayList<>();

        // Load all questions from DB
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM questions");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                questions.add(new Question(
                        rs.getString("question_text"),
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4"),
                        rs.getString("answer")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error loading questions:");
            e.printStackTrace();
            return 0;
        }

        // Loop over all questions
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            boolean correct = false;

            // Repeat this question until answered correctly
            while (!correct) {
                System.out.println("\nQuestion " + (i + 1) + ": " + q.getText());
                System.out.println("1. " + q.getOpt1());
                System.out.println("2. " + q.getOpt2());
                System.out.println("3. " + q.getOpt3());
                System.out.println("4. " + q.getOpt4());

                int ans = 0;
                while (true) {
                    System.out.print("Your answer (1-4): ");
                    if (sc.hasNextInt()) {
                        ans = sc.nextInt();
                        sc.nextLine(); // clear newline
                        if (ans >=1 && ans <=4) break;
                        else System.out.println("Enter a number between 1 and 4!");
                    } else {
                        System.out.println("Invalid input! Enter 1-4.");
                        sc.next(); // clear invalid input
                    }
                }

                String selectedOption = "";
                if (ans == 1) selectedOption = q.getOpt1();
                else if (ans == 2) selectedOption = q.getOpt2();
                else if (ans == 3) selectedOption = q.getOpt3();
                else if (ans == 4) selectedOption = q.getOpt4();

                if (selectedOption.equals(q.getAnswer())) {
                    System.out.println("✅ Correct!");
                    score++;
                    correct = true; // move to next question
                } else {
                    System.out.println("❌ Wrong! Try again.");
                    // same question repeats
                }
            }
        }

        return score;
    }
}
