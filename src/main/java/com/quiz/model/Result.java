package com.quiz.model;
import java.sql.Timestamp;
public class Result {
	    private int resultId;
	    private int userId;
	    private int score;
	    private Timestamp quizDate;

	    // No-argument constructor
	    public Result() {
	    }

	    // Parameterized constructor
	    public Result(int userId, int score) {
	        this.userId = userId;
	        this.score = score;
	    }

	    // Getters & Setters
	    public int getResultId() {
	        return resultId;
	    }

	    public void setResultId(int resultId) {
	        this.resultId = resultId;
	    }

	    public int getUserId() {
	        return userId;
	    }

	    public void setUserId(int userId) {
	        this.userId = userId;
	    }

	    public int getScore() {
	        return score;
	    }

	    public void setScore(int score) {
	        this.score = score;
	    }

	    public Timestamp getQuizDate() {
	        return quizDate;
	    }

	    public void setQuizDate(Timestamp quizDate) {
	        this.quizDate = quizDate;
	    }
}



