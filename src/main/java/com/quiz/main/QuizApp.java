package com.quiz.main;

import com.quiz.dao.UserDAO;
import com.quiz.dao.QuestionDAO;
import com.quiz.dao.ResultDAO;

import java.util.Scanner;

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create DAO instances
        UserDAO userDAO = new UserDAO();
        QuestionDAO questionDAO = new QuestionDAO();
        ResultDAO resultDAO = new ResultDAO();

        System.out.println("🎮 Welcome to Smart Quiz Game 🎮");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Login user
        int userId = userDAO.loginUser(username, password);

        if (userId > 0) {
            System.out.println("✅ Login successful");

            // Start quiz
            int score = questionDAO.startQuiz(sc);

            // Save result
            resultDAO.saveResult(userId, score);

            System.out.println("🎯 Your Score: " + score);

        } else {
            System.out.println("❌ Invalid login");
        }

        sc.close();
        System.out.println("Thank you for playing!");
    }
}
