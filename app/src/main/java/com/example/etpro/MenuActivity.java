package com.example.etpro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private Button protocolo1Button;
    private Button protocolo2Button;

    private LinearLayout groupBtn1;
    private LinearLayout groupBtn2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // --- Enlazar botones principales ---
        protocolo1Button = findViewById(R.id.protocolo1_button);
        protocolo2Button = findViewById(R.id.protocolo2_button);

        // --- Enlazar botones grupo btn1 ---
        Button greetingsQuizButton = findViewById(R.id.greetings_quiz_button);
        Button verbalQuizButton = findViewById(R.id.verbal_quiz_button);
        Button appearanceQuizButton = findViewById(R.id.appearance_quiz_button);
        Button digitalQuizButton = findViewById(R.id.digital_quiz_button);
        Button conflictQuizButton = findViewById(R.id.conflict_quiz_button);
        Button protocolQuizButton = findViewById(R.id.protocol_quiz_button);
        groupBtn1 = findViewById(R.id.group_btn1);

        // --- Enlazar botones grupo btn2 ---
        Button meetingsQuizButton = findViewById(R.id.meetings_quiz_button);
        Button formalCommButton = findViewById(R.id.formal_comm_button);
        Button networkingQuizButton = findViewById(R.id.networking_quiz_button);
        Button culturalQuizButton = findViewById(R.id.cultural_quiz_button);
        Button backBtn1 = findViewById(R.id.back_btn1);
        Button backBtn2 = findViewById(R.id.back_btn2);
        groupBtn2 = findViewById(R.id.group_btn2);

        // --- Listener botones de protocolo ---
        protocolo1Button.setOnClickListener(v -> {
            groupBtn1.setVisibility(View.VISIBLE);
            groupBtn2.setVisibility(View.GONE);
            protocolo1Button.setVisibility(View.GONE);
            protocolo2Button.setVisibility(View.GONE);
        });

        protocolo2Button.setOnClickListener(v -> {
            groupBtn2.setVisibility(View.VISIBLE);
            groupBtn1.setVisibility(View.GONE);
            protocolo1Button.setVisibility(View.GONE);
            protocolo2Button.setVisibility(View.GONE);
        });
        backBtn1.setOnClickListener(v -> {
            groupBtn1.setVisibility(View.GONE);          // ocultar grupo 1
            protocolo1Button.setVisibility(View.VISIBLE); // mostrar botones de protocolo
            protocolo2Button.setVisibility(View.VISIBLE);
        });

// Volver desde grupo 2
        backBtn2.setOnClickListener(v -> {
            groupBtn2.setVisibility(View.GONE);          // ocultar grupo 2
            protocolo1Button.setVisibility(View.VISIBLE); // mostrar botones de protocolo
            protocolo2Button.setVisibility(View.VISIBLE);
        });

        // --- Listeners grupo btn1 ---
        greetingsQuizButton.setOnClickListener(v -> openQuiz("GREETINGS"));
        verbalQuizButton.setOnClickListener(v -> openQuiz("VERBAL"));
        appearanceQuizButton.setOnClickListener(v -> openQuiz("APPEARANCE"));
        digitalQuizButton.setOnClickListener(v -> openQuiz("DIGITAL"));
        conflictQuizButton.setOnClickListener(v -> openQuiz("CONFLICT"));
        protocolQuizButton.setOnClickListener(v -> openQuiz("PROTOCOL"));

        // --- Listeners grupo btn2 ---
        meetingsQuizButton.setOnClickListener(v -> openQuiz("MEETINGS"));
        formalCommButton.setOnClickListener(v -> openQuiz("FORMAL_COMM"));
        networkingQuizButton.setOnClickListener(v -> openQuiz("NETWORKING"));
        culturalQuizButton.setOnClickListener(v -> openQuiz("CULTURAL"));
    }
    private void openQuiz(String quizId) {
        Intent intent = new Intent(MenuActivity.this, QuizActivity.class);
        intent.putExtra("QUIZ_ID", quizId);
        startActivity(intent);
    }
    @Override
    protected void onResume() {
        super.onResume();
        groupBtn1.setVisibility(View.GONE);
        groupBtn2.setVisibility(View.GONE);
        protocolo1Button.setVisibility(View.VISIBLE);
        protocolo2Button.setVisibility(View.VISIBLE);
    }
}


