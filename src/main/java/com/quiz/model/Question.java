package com.quiz.model; // put in model package

public class Question {
    private String text, opt1, opt2, opt3, opt4, answer;

    public Question(String text, String opt1, String opt2, String opt3, String opt4, String answer) {
        this.text = text;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.answer = answer;
    }

    // Getters
    public String getText() { return text; }
    public String getOpt1() { return opt1; }
    public String getOpt2() { return opt2; }
    public String getOpt3() { return opt3; }
    public String getOpt4() { return opt4; }
    public String getAnswer() { return answer; }
}
