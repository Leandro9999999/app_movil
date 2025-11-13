package com.example.etpro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class RecommendationsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendations);

        Button startPracticeButton = findViewById(R.id.start_practice_button);

        startPracticeButton.setOnClickListener(v -> {

            String intro = "Ahora, pongamos a prueba lo aprendido. ¡Comencemos!";
            ArrayList<Question> questions = getVerbalCommunicationQuestions();


            Intent intent = new Intent(RecommendationsActivity.this, QuizActivity.class);


            intent.putExtra("QUIZ_TITLE", "Práctica: Comunicación Verbal");
            intent.putExtra("INTRO_TEXT", intro);


            intent.putExtra("QUESTIONS_LIST", questions);


            intent.putExtra("QUIZ_ID", "VERBAL");


            startActivity(intent);
        });
    }

    /**
     * Este método DEFINE y DEVUELVE las preguntas de Comunicación Verbal.
     * Está en el lugar correcto: DENTRO de RecommendationsActivity.
     */
    private ArrayList<Question> getVerbalCommunicationQuestions() {
        ArrayList<Question> list = new ArrayList<>();

        list.add(new Question("Durante un debate en clase... su tono de voz suena agresivo...",
                Arrays.asList("Hablar más alto...", "Mantener un tono calmado...", "Evitar contacto visual...", "Usar gestos exagerados..."),
                1, "Un tono calmado fomenta un diálogo abierto."));

        list.add(new Question("Un estudiante está dando una presentación... pero mira constantemente al suelo...",
                Arrays.asList("Mirar solo al profesor...", "Mantener contacto visual con diferentes personas...", "Leer las notas...", "Girar la cabeza..."),
                1, "El contacto visual crea conexión con la audiencia."));

        list.add(new Question("Durante un trabajo en equipo, un estudiante se sienta con los brazos cruzados...",
                Arrays.asList("Mantener los brazos cruzados...", "Inclinarse y asentir...", "Mirar el teléfono...", "Evitar moverse..."),
                1, "Una postura abierta demuestra interés."));

        list.add(new Question("Un compañero comparte una idea en clase, pero parece inseguro...",
                Arrays.asList("Expresión neutral...", "Fruncir el ceño...", "Sonreír suavemente y asentir...", "Mirar a otro lado..."),
                2, "Una sonrisa suave transmite empatía."));

        list.add(new Question("Durante una discusión... un estudiante usa palabras complicadas...",
                Arrays.asList("Usar más términos técnicos...", "Hablar más rápido...", "Usar palabras simples...", "Repetir las mismas ideas..."),
                2, "La claridad verbal se logra con un lenguaje sencillo."));

        list.add(new Question("Dos estudiantes están discutiendo acaloradamente... uno interrumpe...",
                Arrays.asList("Continuar interrumpiendo...", "Escuchar activamente...", "Ignorar al otro...", "Usar gestos fuertes..."),
                1, "Escuchar activamente fomenta el respeto mutuo."));

        return list;
    }
}