package com.example.etpro;

import android.content.Intent;
import android.content.SharedPreferences; // <-- 1. IMPORTACIÓN NECESARIA
import android.os.Bundle;
import android.preference.PreferenceManager; // <-- 2. IMPORTACIÓN NECESARIA
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private TextToSpeech textToSpeech;
    private boolean isTtsInitialized = false;

    private EditText nameEditText;
    private Button continueButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        nameEditText = findViewById(R.id.name_edit_text);
        continueButton = findViewById(R.id.continue_button);

        textToSpeech = new TextToSpeech(this, this);

        continueButton.setOnClickListener(view -> {
            if (textToSpeech.isSpeaking()) {
                textToSpeech.stop();
                goToMenu();
                return;
            }

            String name = nameEditText.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(MainActivity.this, "Por favor, escribe tu nombre", Toast.LENGTH_SHORT).show();
            } else {

                saveNameToPreferences(name);


                String textoBienvenida = "¡Hola " + name + "! Bienvenido a tu app dedicada a la etiqueta y el protocolo, diseñada para impulsar tu desarrollo personal como estudiante.";
                hablar(textoBienvenida);
            }
        });
    }


    /**
     * 4. Nuevo método que guarda el nombre del usuario en SharedPreferences.
     * @param name El nombre a guardar.
     */
    private void saveNameToPreferences(String name) {

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("USER_NAME", name);

        editor.apply();
    }


    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsInitialized = true;
            setupTtsListener();
            int result = textToSpeech.setLanguage(new Locale("es", "ES"));
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("TTS", "El lenguaje Español no está soportado en este dispositivo.");
            }
        } else {
            Log.e("TTS", "Falló la inicialización del motor de voz.");
        }
    }

    private void setupTtsListener() {
        textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override
            public void onStart(String utteranceId) {}
            @Override
            public void onDone(String utteranceId) {
                runOnUiThread(() -> goToMenu());
            }
            @Override
            public void onError(String utteranceId) {
                runOnUiThread(() -> goToMenu());
            }
        });
    }

    private void hablar(String texto) {
        if (isTtsInitialized) {
            Bundle params = new Bundle();
            params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "WELCOME_ID");
            textToSpeech.speak(texto, TextToSpeech.QUEUE_FLUSH, params, "WELCOME_ID");
        } else {
            goToMenu();
        }
    }

    private void goToMenu() {
        Intent intent = new Intent(MainActivity.this, MenuActivity.class);
        startActivity(intent);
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