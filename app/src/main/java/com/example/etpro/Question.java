package com.example.etpro;

import java.io.Serializable;
import java.util.List;


public class Question implements Serializable {
    private String questionText;
    private List<String> options;
    private int correctAnswerIndex;
    private String feedback;
    public Question(String questionText, List<String> options, int correctAnswerIndex, String feedback) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
        this.feedback = feedback;
    }

    // Métodos para obtener los datos (getters)
    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public String getFeedback() {
        return feedback;
    }
}