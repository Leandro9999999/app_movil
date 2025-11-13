package com.example.etpro;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.speech.tts.TextToSpeech; // Asegúrate de que la importación sea correcta
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Locale;

public class ResultsActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private TextView resultMessageText, scoreText, reviewTitleText, incorrectAnswersText;
    private Button backToMenuButton;

    private TextToSpeech textToSpeech;
    private boolean isTtsInitialized = false;

    private String speechToSay = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);


        resultMessageText = findViewById(R.id.result_message_text);
        scoreText = findViewById(R.id.score_text);
        backToMenuButton = findViewById(R.id.back_to_menu_button);
        reviewTitleText = findViewById(R.id.review_title_text);
        incorrectAnswersText = findViewById(R.id.incorrect_answers_text);

        // Lógica de Resultados
        int score = getIntent().getIntExtra("SCORE", 0);
        int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 0);
        String userName = getUserNameFromPrefs();

        scoreText.setText("Tu puntuación: " + score + " de " + totalQuestions);

        if (score <= 3) {
            String message = "Oh, " + userName + "...";
            speechToSay = userName + ", tu puntuación es de " + score + " sobre " + totalQuestions + ". No te preocupes, la práctica hace al maestro. ¡Sigue intentándolo!";
            resultMessageText.setText(message);
        } else {
            String message = "¡Felicidades, " + userName + "!";
            speechToSay = "¡Excelente trabajo " + userName + "! Tu puntuación es de " + score + " sobre " + totalQuestions + ". ¡Sigue así!";
            resultMessageText.setText(message);
        }

        // Lógica para mostrar errores (opcional pero recomendado)
        ArrayList<Question> incorrectOptionAnswers = (ArrayList<Question>) getIntent().getSerializableExtra("INCORRECT_ANSWERS");
        if (incorrectOptionAnswers != null && !incorrectOptionAnswers.isEmpty()) {
            reviewTitleText.setVisibility(View.VISIBLE);
            StringBuilder reviewBuilder = new StringBuilder();
            for (Question q : incorrectOptionAnswers) {
                reviewBuilder.append("Pregunta: ").append(q.getQuestionText()).append("\n");
                reviewBuilder.append("Feedback: ").append(q.getFeedback()).append("\n\n");
            }
            incorrectAnswersText.setText(reviewBuilder.toString());
        }

        textToSpeech = new TextToSpeech(this, this);

        backToMenuButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultsActivity.this, MenuActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private String getUserNameFromPrefs() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        return prefs.getString("USER_NAME", "amigo");
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsInitialized = true;
            int result = textToSpeech.setLanguage(new Locale("es", "ES"));


            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("TTS", "El lenguaje Español no está soportado.");
            } else {
                hablar(speechToSay);
            }
        } else {
            Log.e("TTS", "Falló la inicialización de TextToSpeech.");
        }
    }

    private void hablar(String texto) {
        if (isTtsInitialized && !texto.isEmpty()) {
            textToSpeech.speak(texto, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }
}