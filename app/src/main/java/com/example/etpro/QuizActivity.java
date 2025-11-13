package com.example.etpro;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private LinearLayout introLayout, quizLayout;
    private TextView introText, questionCounterText, questionText;
    private Button optionA, optionB, optionC, optionD;
    private List<Button> optionButtons;
    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private ArrayList<Question> incorrectAnswers = new ArrayList<>();
    private boolean answerChecked = false;

    private TextToSpeech textToSpeech;
    private boolean isTtsInitialized = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Enlazamos todos los elementos de la UI
        introLayout = findViewById(R.id.intro_layout);
        quizLayout = findViewById(R.id.quiz_layout);
        introText = findViewById(R.id.intro_text);
        questionCounterText = findViewById(R.id.question_counter_text);
        questionText = findViewById(R.id.question_text);
        optionA = findViewById(R.id.option_a_button);
        optionB = findViewById(R.id.option_b_button);
        optionC = findViewById(R.id.option_c_button);
        optionD = findViewById(R.id.option_d_button);
        optionButtons = Arrays.asList(optionA, optionB, optionC, optionD);


        String quizId = getIntent().getStringExtra("QUIZ_ID");
        String introString = "";


        // --- BLOQUE IF / ELSE IF ÚNICO Y CORREGIDO ---
        if ("PROTOCOL".equals(quizId)) { // El nuevo módulo
            loadEventProtocolQuestions();
            introString = "Cubre comportamientos en ocasiones formales, como llegar a tiempo...";
            setTitle("Protocolo Básico en Eventos");
        } else if ("GREETINGS".equals(quizId)) {
            loadGreetingsQuestions();
            introString = "Estas normas de cortesía son reglas básicas de respeto y consideración...";
            setTitle("Etiquetas básicas de saludos");
        } else if ("VERBAL".equals(quizId)) {
            loadVerbalCommunicationQuestions();
            introString = "Cubre el uso apropiado de palabras, tono de voz, lenguaje corporal...";
            setTitle("Etiqueta en Comunicación Verbal");
        } else if ("APPEARANCE".equals(quizId)) {
            loadAppearanceQuestions();
            introString = "Se trata de elegir ropa y grooming adecuado según el contexto...";
            setTitle("Etiqueta en Vestimenta y Apariencia");
        } else if ("DIGITAL".equals(quizId)) {
            loadDigitalEtiquetteQuestions();
            introString = "Son normas que debes de seguir para interacciones online...";
            setTitle("Etiqueta Digital y en Redes");
        } else if ("CONFLICT".equals(quizId)) {
            loadConflictManagementQuestions(); // El método que faltaba
            introString = "Resolver desacuerdos con calma, escuchar activamente y mantener la cortesía...";
            setTitle("Manejo de Conflictos");
        }
        else if ("MEETINGS".equals(quizId)) {
            loadMeetingProtocolQuestions(); // Llamamos al nuevo método
            introString = "Incluye reconocer roles de autoridad, contribuir de forma ordenada y usar lenguaje respetuoso...";
            setTitle("Protocolo en Reuniones");
        }
        else if ("FORMAL_COMM".equals(quizId)) {
            loadFormalCommQuestions(); // Nuevo método
            introString = "Te ayudará a redactar cartas, emails o informes con estructura profesional...";
            setTitle("Comunicaciones Formales");
        }

        else if ("MEETINGS".equals(quizId)) {
            loadMeetingProtocolQuestions();
            introString = "Incluye reconocer roles de autoridad...";
            setTitle("Protocolo en Reuniones");
        }
// --- INICIO: AÑADIR ESTOS DOS BLOQUES ---
        else if ("NETWORKING".equals(quizId)) {
            loadNetworkingQuestions(); // Nuevo método
            introString = "Enfoca en intercambiar contactos, hacer follow-up y comportarse en ferias o conferencias...";
            setTitle("Eventos y Networking");
        }
        else if ("CULTURAL".equals(quizId)) {
            loadCulturalProtocolQuestions(); // Nuevo método
            introString = "Aprende a adaptarte a diferentes contextos culturales con respeto y sensibilidad...";
            setTitle("Protocolo Cultural");
        }
// --- FIN ---

        introText.setText(introString);
        textToSpeech = new TextToSpeech(this, this);
    }





    private void loadGreetingsQuestions() {
        questionList = new ArrayList<>();

        // Escenario 1: Reunión familiar
        questionList.add(new Question("Estás en una reunión familiar en La Paz. Tu tía abuela, a quien respetas mucho, se acerca sonriendo. ¿Cómo la saludas?",
                Arrays.asList("Apretón de mano firme", "Beso en la mejilla y un abrazo", "Hacer una mueca", "Saludo verbal: \"¡Tía, qué alegría verte!\""),
                1, // Respuesta correcta: b
                "El apretón de mano es formal y podría parecer frío. Un beso en la mejilla o un abrazo sería más apropiado para mostrar respeto y cariño."));

        // Escenario 2: Presentación en empresa
        questionList.add(new Question("En una reunión en una empresa, debes presentar a tu colega Ana, nueva ingeniera, a tu gerente. ¿De qué manera lo harías?",
                Arrays.asList("\"Permítame presentarle a Ana, nuestra nueva ingeniera de software.\"", "\"Ella es Ana, trabaja conmigo.\"", "\"Jefe, aquí está Ana.\""),
                0, // Respuesta correcta: a
                "La frase fue demasiado casual. Una opción como 'Permítame presentarle...' habría destacado el rol de Ana con respeto."));

        // Pregunta de Escenario 2
        questionList.add(new Question("¿Qué gesto acompañas a tu presentación?",
                Arrays.asList("Apretón de mano al jefe", "Abrazo y beso en la mejilla al jefe", "Ningún gesto"),
                0, // Respuesta correcta: a
                "En un contexto profesional, un apretón de mano firme al jefe refuerza la formalidad. No hacer ningún gesto podría parecer distante."));

        // Escenario 3: Festival de la Alasita
        questionList.add(new Question("En el Festival de la Alasita, te acercas a un artesano aimara que vende ekekos. ¿Cómo lo saludas?",
                Arrays.asList("Apretón de mano firme", "\"Kamisaraki\" (hola en aimara) con una sonrisa", "\"Buenos días, ¿cómo está?\""),
                1, // Respuesta correcta: b
                "¡ Saludar con 'Kamisaraki' muestra respeto por la cultura aimara y crea un vínculo cálido con el artesano."));

        // Pregunta 4: Entrevista laboral
        questionList.add(new Question("Estás en una entrevista laboral en una empresa en Cochabamba. ¿Cómo saludas al entrevistador?",
                Arrays.asList("Apretón de mano firme", "Beso en la mejilla", "\"Hola, ¿qué tal?\" sin contacto físico", "Inclinación ligera"),
                0, // Respuesta correcta: a
                "Un apretón de mano firme es ideal en una entrevista laboral, ya que proyecta confianza y profesionalismo. El beso en la mejilla es demasiado informal."));

        // Escenario 5: Estudiante internacional
        questionList.add(new Question("Presentas a tu compañero Juan a un estudiante internacional de Japón en un congreso.",
                Arrays.asList("\"Permítame presentarle a Juan, estudiante de Ingeniería...\" + Inclinación ligera.", "\"Este es Juan, estudia Ingeniería.\" + Apretón de mano.", "\"¡Hola, él es Juan, súper buena onda!\" + Abrazo."),
                0, // Respuesta correcta: a
                " La presentación fue clara y la inclinación mostró respeto por la cultura japonesa. El abrazo y el tono informal podrían incomodar."));

        // Escenario 6: Mesa redonda con profesores
        questionList.add(new Question("En una mesa redonda, presentas a tu compañera Sofía a un grupo de profesores.",
                Arrays.asList("\"Permítanme presentarles a Sofía, estudiante de Literatura, quien presentó un ensayo...\"", "\"Ella es Sofía, estudia Literatura.\"", "\"Sofía, eh, ella hace cosas de libros.\""),
                0, // Respuesta correcta: a
                " Tu presentación fue clara, respetuosa y destacó los logros de Sofía, facilitando que los profesores se interesen por ella."));
    }
    // Este método va DENTRO de tu clase QuizActivity.java

    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadVerbalCommunicationQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Un tono adecuado
        questionList.add(new Question("Durante un debate en clase, un estudiante está explicando su punto de vista, pero su tono de voz suena agresivo, lo que hace que sus compañeros se sientan incómodos. ¿Cuál es la mejor manera de ajustar su comunicación para transmitir su mensaje de forma efectiva?",
                Arrays.asList(
                        "Hablar más alto para enfatizar su punto.",
                        "Mantener un tono calmado, claro y respetuoso.",
                        "Evitar el contacto visual para no intimidar a los demás.",
                        "Usar gestos exagerados para reforzar su argumento."
                ),
                1, // Respuesta correcta: b
                "Un tono calmado y respetuoso fomenta un ambiente de diálogo abierto, reduce conflictos y permite que las ideas se escuchen con claridad."));

        // Actividad 2: Contacto Visual en Presentaciones
        questionList.add(new Question("Un estudiante está dando una presentación frente a la clase, pero mira constantemente al suelo o a sus notas, lo que dificulta que los demás se conecten con su mensaje. ¿Qué debería hacer para mejorar su comunicación no verbal?",
                Arrays.asList(
                        "Mirar solo al profesor para sentirse más seguro.",
                        "Mantener contacto visual con diferentes personas en la audiencia.",
                        "Leer las notas en voz alta sin mirar a nadie.",
                        "Girar la cabeza rápidamente para abarcar toda la sala."
                ),
                1, // Respuesta correcta: b
                "El contacto visual crea conexión con la audiencia, transmite confianza y mantiene la atención de los oyentes."));

        // Actividad 3: Lenguaje Corporal en Colaboraciones
        questionList.add(new Question("Durante un trabajo en equipo, un estudiante se sienta con los brazos cruzados y el cuerpo inclinado hacia atrás, lo que da la impresión de que no está interesado en la discusión. ¿Qué lenguaje corporal debería adoptar para mostrar interés y colaboración?",
                Arrays.asList(
                        "Mantener los brazos cruzados para parecer serio.",
                        "Inclinarse ligeramente hacia adelante y asentir ocasionalmente.",
                        "Mirar el teléfono para tomar notas rápidas.",
                        "Evitar moverse para no distraer al grupo."
                ),
                1, // Respuesta correcta: b
                "Una postura abierta y gestos como asentir demuestran interés, empatía y disposición para colaborar."));

        // Actividad 4: Expresiones Faciales y Empatía
        questionList.add(new Question("Un compañero comparte una idea en clase, pero parece inseguro. Otro estudiante quiere mostrar empatía y apoyo para animarlo a seguir participando. ¿Cuál es la mejor forma de usar expresiones faciales en esta situación?",
                Arrays.asList(
                        "Mantener una expresión neutral para no distraer.",
                        "Fruncir el ceño para indicar que está analizando la",
                        "Sonreír suavemente y asentir para mostrar apoyo.",
                        "Mirar hacia otro lado para darle espacio al compañero."
                ),
                2, // Respuesta correcta: c
                "Una sonrisa suave y un asentimiento transmiten empatía, apoyo y ánimo, creando un ambiente positivo."));

        // Actividad 5: Claridad en la Expresión Verbal
        questionList.add(new Question("Durante una discusión en clase, un estudiante usa palabras complicadas y frases largas, lo que confunde a sus compañeros. ¿Qué debería hacer para mejorar la claridad de su mensaje?",
                Arrays.asList(
                        "Usar más términos técnicos para sonar profesional.",
                        "Hablar más rápido para cubrir más ideas.",
                        "Usar palabras simples y frases cortas para explicar su punto.",
                        "Repetir las mismas ideas varias veces para asegurarse de que se entiendan."
                ),
                2, // Respuesta correcta: c
                "La claridad verbal se logra con un lenguaje sencillo y directo, facilitando la comprensión y el diálogo."));

        // Actividad 6: Resolución de Conflictos
        questionList.add(new Question("Dos estudiantes están discutiendo acaloradamente en un debate y uno de ellos interrumpe constantemente al otro, lo que aumenta la tensión. ¿Cuál es la mejor estrategia para mejorar la comunicación y reducir el conflicto?",
                Arrays.asList(
                        "Continuar interrumpiendo para defender su punto.",
                        "Escuchar activamente, esperar su turno y responder con calma.",
                        "Ignorar al otro estudiante y hablar con el profesor.",
                        "Usar gestos fuertes para mostrar que está en desacuerdo."
                ),
                1, // Respuesta correcta: b
                "Escuchar activamente y responder con calma fomenta el respeto mutuo, reduce la tensión y permite un diálogo constructivo."));
    }


    private void loadAppearanceQuestions() {
        questionList = new ArrayList<>();

        // Escenario 1: Vestimenta para una Presentación en Clase
        questionList.add(new Question("Un estudiante debe realizar una presentación formal en clase sobre un proyecto académico. ¿Qué vestimenta es más adecuada para proyectar profesionalismo y confianza?",
                Arrays.asList(
                        "Camiseta casual, jeans rotos y zapatillas deportivas.",
                        "Camisa de vestir, pantalones de vestir o falda, y zapatos formales.",
                        "Sudadera con capucha y leggings.",
                        "Camiseta polo y jeans oscuros."
                ),
                1, // Respuesta correcta: b
                "Una camisa de vestir con pantalones o falda y zapatos formales refleja profesionalismo y respeta el contexto académico formal, aumentando la confianza y la percepción positiva."));

        // Actividad 2: Grooming para una Entrevista Académica
        questionList.add(new Question("Una estudiante tiene una entrevista para una beca universitaria. ¿Qué práctica de grooming es esencial para causar una buena impresión?",
                Arrays.asList(
                        "Llevar el cabello desarreglado para parecer auténtica.",
                        "Mantener el cabello limpio, peinado y recogido si es largo.",
                        "Usar esmalte de uñas brillante para destacar.",
                        "No preocuparse por el cuidado facial, ya que no es relevante."
                ),
                1, // Respuesta correcta: b
                "Un cabello limpio y ordenado proyecta profesionalismo y atención al detalle, tanto en hombres como en mujeres esto es clave en entrevistas formales."));

        // Actividad 3: Vestimenta para un Evento de Networking
        questionList.add(new Question("Un estudiante asiste a un evento de networking con profesionales de su carrera. ¿Qué atuendo es más adecuado para este entorno?",
                Arrays.asList(
                        "Traje formal completo (chaqueta, camisa, corbata o vestido formal).",
                        "Camiseta estampada y pantalón de tela.",
                        "Ropa deportiva elegante.",
                        "Jeans y una chaqueta casual."
                ),
                0, // Respuesta correcta: a
                "Un traje formal refleja seriedad y preparación para un entorno profesional, facilitando conexiones positivas."));

        // Actividad 4: Accesorios en un Entorno Académico
        questionList.add(new Question("Un estudiante quiere usar accesorios para complementar su atuendo en una clase importante. ¿Qué accesorios son más apropiados?",
                Arrays.asList(
                        "Múltiples pulseras ruidosas y un sombrero grande.",
                        "Un reloj discreto y aretes pequeños (para mujeres).",
                        "Gafas de sol grandes dentro del aula.",
                        "Una bufanda colorida y anillos grandes."
                ),
                1, // Respuesta correcta: b
                "Los accesorios discretos complementan la vestimenta sin distraer, manteniendo una imagen profesional."));

        // Actividad 5: Vestimenta para un Día Regular en la Universidad
        questionList.add(new Question("Un estudiante asiste a clases regulares en la universidad. ¿Qué atuendo es adecuado para un día típico, manteniendo una imagen pulcra?",
                Arrays.asList(
                        "Pijama cómodo y pantuflas.",
                        "Camisa polo, jeans oscuros y zapatillas limpias.",
                        "Camiseta arrugada y shorts deportivos.",
                        "Ropa formal completa “traje” o vestido extrovertido."
                ),
                1, // Respuesta correcta: b
                "Un atuendo casual pero pulcro (polo y jeans) es práctico y refleja respeto por el entorno académico."));

        // Actividad 6: Colores Adecuados para una Entrevista Profesional
        questionList.add(new Question("Un estudiante se prepara para una entrevista de pasantía. ¿Qué combinación de colores es más adecuada para proyectar profesionalismo?",
                Arrays.asList(
                        "Colores brillantes como rojo y amarillo.",
                        "Tonos neutros como azul marino, gris o blanco.",
                        "Estampados llamativos con muchos colores.",
                        "Colores neón para destacar."
                ),
                1, // Respuesta correcta: b
                "Los colores neutros transmiten seriedad y profesionalismo, ideales para entrevistas."));
    }



    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadDigitalEtiquetteQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Escribir un Correo Electrónico Profesional
        questionList.add(new Question("Debes enviar un correo a un profesor solicitando una reunión para discutir un proyecto. ¿Cuál es la mejor manera de estructurar el correo para mostrar respeto y profesionalismo?",
                Arrays.asList(
                        "Asunto: Hola! Cuerpo: Oye, necesito hablar del proyecto, cuando puedes?",
                        "Asunto: Solicitud de Reunión para Proyecto. Cuerpo: Estimado/a Prof. [Apellido], Espero se encuentre bien...",
                        "Asunto: REUNIÓN URGENTE. Cuerpo: NECESITO HABLAR DEL PROYECTO ASAP, DIME CUÁNDO.",
                        "Asunto: Proyecto. Cuerpo: Hola, quiero hablar del proyecto, estás libre mañana?"
                ),
                1, // Respuesta correcta: b
                "Un correo con un asunto claro, un tono respetuoso y una estructura formal (saludo, cuerpo, despedida) refleja profesionalismo y aumenta la probabilidad de una respuesta positiva."));

        // Actividad 2: Comentar en un Foro Académico
        questionList.add(new Question("Un compañero comparte un borrador de su presentación en un foro de clase en línea. Quieres darle retroalimentación constructiva. ¿Qué comentario es más apropiado?",
                Arrays.asList(
                        "“Está bien, pero no es muy creativo, podrías mejorar.”",
                        "“¡Buen trabajo! Sugiero agregar más ejemplos prácticos para reforzar tus puntos. ¡Sigue así!”",
                        "“No me gustó mucho, deberías cambiar todo el diseño.”",
                        "“Se ve decente, pero no sé, le falta algo.”"
                ),
                1, // Respuesta correcta: b
                "Un comentario constructivo es positivo, específico y motivador, fomentando la colaboración y el respeto en el foro."));

        // Actividad 3: Respetar la Privacidad en Redes Sociales
        questionList.add(new Question("Quieres compartir una foto de un evento universitario en tus redes sociales, donde aparecen varios compañeros. ¿Qué deberías hacer para respetar su privacidad?",
                Arrays.asList(
                        "Publicar la foto y etiquetar a todos para darles crédito.",
                        "Pedir permiso a cada persona en la foto antes de publicarla y solo etiquetar a quienes lo aprueben.",
                        "Subir la foto sin etiquetar a nadie, pero con un comentario público sobre el evento.",
                        "Publicarla en una historia temporal sin pedir permiso, ya que desaparecerá en 24 horas."
                ),
                1, // Respuesta correcta: b
                "Pedir consentimiento antes de publicar fotos de otras personas respeta su privacidad y evita posibles incomodidades o problemas."));

        // Actividad 4: Responder en un Chat Grupal Profesional
        questionList.add(new Question("En un chat grupal de un proyecto académico, un compañero escribe un mensaje en MAYÚSCULAS que parece agresivo. ¿Cómo deberías responder para mantener una comunicación profesional?",
                Arrays.asList(
                        "Responder también en MAYÚSCULAS para igualar su tono.",
                        "Responder con calma, en un tono normal, enfocándote en los detalles del proyecto.",
                        "Ignorar el mensaje porque parece grosero.",
                        "Llamar la atención al compañero en el chat por usar mayúsculas."
                ),
                1, // Respuesta correcta: b
                "Responder con calma y profesionalismo mantiene la conversación productiva y modela una buena etiqueta digital, evitando escalar conflictos."));

        // Actividad 5: Crear un Perfil Profesional en Redes
        questionList.add(new Question("Estás creando un perfil en una red profesional como LinkedIn para conectar con posibles empleadores. ¿Qué elementos deberías incluir para construir una reputación digital positiva?",
                Arrays.asList(
                        "Una foto casual con amigos y una biografía con frases como “¡Listo para cualquier reto, contáctame!”",
                        "Una foto profesional, tu experiencia académica y una biografía breve sobre tus metas profesionales.",
                        "Una foto con ropa formal y una biografía vacía para mantener privacidad.",
                        "Una foto divertida y un resumen con emojis y frases informales."
                ),
                1, // Respuesta correcta: b
                "Un perfil con una foto profesional y una biografía clara y orientada a objetivos laborales proyecta credibilidad y seriedad."));
    }



    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadConflictManagementQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Disculpa por Interrumpir una Discusión
        questionList.add(new Question("Durante una discusión en clase, interrumpes accidentalmente a un compañero mientras expone su idea. ¿Qué frase usarías para disculparte cortésmente y retomar la conversación?",
                Arrays.asList(
                        "“Lo siento, pero mi idea es aporta más al trabajo.”",
                        "“Perdón por interrumpir, por favor continúa con tu idea”",
                        "“No quería, pero sigamos con lo mío.”",
                        "“Tranquilo, ya terminé, sigue tú.”"
                ),
                1, // Respuesta correcta: b
                "Disculparse sinceramente y ceder el turno muestra cortesía, respeta al compañero y mantiene un ambiente colaborativo."));

        // Actividad 2: Responder a un Compañero Frustrado
        questionList.add(new Question("Un compañero de equipo está frustrado porque no entiende una tarea grupal. ¿Cómo le respondes para calmar la situación y ofrecer ayuda?",
                Arrays.asList(
                        "“No es tan difícil, solo lee las instrucciones.”",
                        "“Entiendo que puede ser confuso. ¿Quieres que revisemos las instrucciones juntos?”",
                        "“Si no lo entiendes, es porque no pusiste atención.”",
                        "“Eso no es mi problema, habla con el profesor.”"
                ),
                1, // Respuesta correcta: b
                "Mostrar empatía y ofrecer ayuda fomenta la colaboración y reduce la tensión, creando un entorno de apoyo."));

        // Actividad 3: Manejar una Crítica en un Proyecto Grupal
        questionList.add(new Question("Durante una reunión de un proyecto técnico, un compañero critica tu contribución diciendo que “no es lo suficientemente detallada”. ¿Cómo respondes para mantener la cortesía y avanzar en la discusión?",
                Arrays.asList(
                        "“Si no te gusta, hazlo tú mismo.”",
                        "“Gracias por tu comentario. ¿Podrías sugerir qué detalles añadir para mejorarlo?”",
                        "“No estoy de acuerdo, mi parte está perfecta.”",
                        "“No creo que sea justo, todos están de acuerdo conmigo.”"
                ),
                1, // Respuesta correcta: b
                "Agradecer el comentario y pedir sugerencias específicas muestra apertura, cortesía y disposición para colaborar, evitando conflictos."));

        // Actividad 4: Malentendido Cultural en una Clase Multinacional
        questionList.add(new Question("En una clase con estudiantes internacionales, un compañero interpreta un gesto tuyo (como un pulgar arriba) como ofensivo debido a diferencias culturales. ¿Cómo manejas el malentendido?",
                Arrays.asList(
                        "“No es mi culpa si no entiendes el gesto, es común aquí.”",
                        "“Perdón si te ofendí, no era mi intención. ¿Podrías explicarme cómo se interpreta en tu cultura?”",
                        "“No te lo tomes personal, solo era un gesto.”",
                        "“Voy a evitar usar gestos para no causar más problemas.”"
                ),
                1, // Respuesta correcta: b
                "Disculparse con empatía y mostrar curiosidad por la otra cultura resuelve el malentendido y fortalece la relación."));

        // Actividad 5: Negociar una Idea en un Debate Académico
        questionList.add(new Question("Durante un debate en clase, un compañero insiste en una idea que no te convence. ¿Cómo expresas tu desacuerdo manteniendo la cortesía?",
                Arrays.asList(
                        "“Eso no tiene sentido, mi idea es claramente mejor.”",
                        "“Entiendo tu punto, pero creo que otra perspectiva podría ser más efectiva. ¿Qué opinas de esto?”",
                        "“No estoy de acuerdo, vamos a votar para decidir.”",
                        "“No vale la pena discutirlo, hagamos lo que quieras.”"
                ),
                1, // Respuesta correcta: b
                "Reconocer la idea del otro y proponer una alternativa con respeto fomenta un diálogo constructivo y colaborativo."));
    }




    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadEventProtocolQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Orden de Asientos en una Cena Familiar
        questionList.add(new Question("Estás organizando los asientos para una cena familiar formal. ¿Cómo asignas los lugares para mostrar respeto según la precedencia?",
                Arrays.asList(
                        "Los más jóvenes se sientan en la cabecera para darles protagonismo.",
                        "Los mayores o el anfitrión se sientan en la cabecera, seguidos por edad o rol.",
                        "Todos eligen su asiento libremente para evitar conflictos.",
                        "Los niños se sientan primero para que estén cómodos."
                ),
                1, // Respuesta correcta: b
                "La precedencia fomenta respeto organizado, asignando los lugares de honor (cabecera) a los mayores o al anfitrión, seguido por edad o rol."));

        // Actividad 2: Aplaudir Apropiadamente en una Ceremonia
        questionList.add(new Question("Asistes a una ceremonia de premiación en tu escuela. ¿Cuándo es el momento adecuado para aplaudir?",
                Arrays.asList(
                        "Aplaudir al azar durante el discurso del orador.",
                        "Aplaudir al inicio para mostrar entusiasmo.",
                        "Aplaudir solo después de que cada premiado reciba su reconocimiento.",
                        "No aplaudir para no interrumpir el evento."
                ),
                2, // Respuesta correcta: c
                "Aplaudir después de cada premiado muestra respeto y reconocimiento sin interrumpir el flujo de la ceremonia."));

        // Actividad 3: Protocolo de Entrada en una Graduación Técnica
        questionList.add(new Question("Participas en una graduación técnica como estudiante destacado. ¿Cuál es el protocolo correcto para entrar al escenario?",
                Arrays.asList(
                        "Entrar corriendo para llegar rápido al escenario.",
                        "Entrar con amigos para mostrar unidad.",
                        "Subir directamente al escenario para saludar al público.",
                        "Caminar con calma, siguiendo el orden indicado, y esperar tu turno para subir."
                ),
                3, // Respuesta correcta: d
                "Caminar con calma y seguir el orden establecido respeta el protocolo y proyecta profesionalismo en eventos formales."));

        // Actividad 4: Saludo Apropiado en un Evento Formal
        questionList.add(new Question("Al llegar a una conferencia académica, ¿cómo saludas a un ponente importante?",
                Arrays.asList(
                        "Con un apretón de manos firme y un “Es un placer conocerlo/a”.",
                        "Con un abrazo para mostrar cercanía.",
                        "Con un “¡Qué tal!” y una palmada en la espalda.",
                        "Evitas saludar para no interrumpir."
                ),
                0, // Respuesta correcta: a
                "Un apretón de manos y un saludo formal muestran respeto y adaptabilidad en un entorno profesional."));

        // Actividad 5: Manejo de Retrasos
        questionList.add(new Question("Llegas 10 minutos tarde a una ceremonia formal. ¿Qué haces para mantener el protocolo?",
                Arrays.asList(
                        "Entras corriendo y te sientas en el primer lugar disponible.",
                        "Esperas en la entrada hasta un momento apropiado y te sientas discretamente.",
                        "Anuncias tu llegada para disculparte públicamente.",
                        "No asistes para evitar interrumpir."
                ),
                1, // Respuesta correcta: b
                "Entrar discretamente minimiza la interrupción y respeta el desarrollo del evento."));
    }



// Este método va DENTRO de tu clase QuizActivity.java

    private void loadMeetingProtocolQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Seguir la Agenda en una Asamblea Comunitaria
        questionList.add(new Question("Participas en una asamblea comunitaria donde se discute un proyecto escolar. ¿Cómo sigues la agenda para mostrar respeto?",
                Arrays.asList(
                        "Hablas cuando quieras para compartir tus ideas rápidamente.",
                        "Esperas tu turno según el orden de la agenda y levantas la mano para hablar.",
                        "Levantas la mano y empiezas a hablar.",
                        "No participas para no equivocarte."
                ),
                1, // Respuesta correcta: b
                "Seguir la agenda y respetar los turnos muestra orden y respeto por los demás participantes."));

        // Actividad 2: Respetar Turnos en una Junta de Carrera
        questionList.add(new Question("En una junta de la carrera de administración, un profesor está explicando un proyecto. Quieres hacer una pregunta. ¿Qué haces?",
                Arrays.asList(
                        "Interrumpes para hacer tu pregunta inmediatamente.",
                        "Esperas al final, aunque olvides tu pregunta.",
                        "Envías un mensaje al chat grupal para no interrumpir.",
                        "Levantas la mano y esperas a que te den la palabra."
                ),
                3, // Respuesta correcta: d
                "Levantar la mano y esperar el turno respeta la jerarquía y mantiene el orden en la reunión."));

        // Actividad 3: Protocolo para Interrupciones
        questionList.add(new Question("Durante una reunión, necesitas interrumpir para aclarar un punto importante. ¿Cuál es la forma más respetuosa de hacerlo?",
                Arrays.asList(
                        "“Perdón, pero necesito hablar ahora.”",
                        "Esperas al final, aunque el punto sea urgente.",
                        "Levantas la voz para que te escuchen.",
                        "“Disculpen la interrupción, ¿puedo aclarar un punto brevemente?”"
                ),
                3, // Respuesta correcta: d
                "Una interrupción cortés con una disculpa mantiene el respeto y el orden en la reunión."));

        // Actividad 4: Uso de Lenguaje Respetuoso
        questionList.add(new Question("Diriges una pregunta a un superior en una reunión. ¿Qué frase es más adecuada?",
                Arrays.asList(
                        "“Oye, ¿por qué no hacemos esto diferente?”",
                        "“No estoy seguro de que eso funcione, ¿y si cambiamos?”",
                        "“Estimado/a [Nombre], ¿podríamos considerar otra perspectiva para este punto?”",
                        "“¿Puedes explicar eso otra vez? No lo entendí.”"
                ),
                2, // Respuesta correcta: c
                "Un lenguaje formal y respetuoso reconoce la jerarquía y fomenta una comunicación efectiva."));

        // Actividad 5: Respetar la Agenda
        questionList.add(new Question("La reunión se desvía del tema principal. ¿Cómo propones volver a la agenda?",
                Arrays.asList(
                        "“Esto no tiene nada que ver, volvamos al tema.”",
                        "Sigues hablando del nuevo tema para no interrumpir.",
                        "“Dejemos de hablar de esto, no es importante.”",
                        "“Gracias por las ideas, ¿podríamos retomar el punto de la agenda?”"
                ),
                3, // Respuesta correcta: d
                "Proponer volver a la agenda con cortesía mantiene el enfoque y respeta el tiempo de todos."));

        // Actividad 6: Manejo de Conflictos en Reuniones
        questionList.add(new Question("Dos compañeros discuten acaloradamente en una reunión. ¿Cómo intervienes respetuosamente?",
                Arrays.asList(
                        "“Entiendo ambos puntos, ¿podemos discutir esto con calma para encontrar una solución?”",
                        "“Para, esto es una pérdida de tiempo.”",
                        "Apoyas a uno para terminar la discusión rápido.",
                        "Ignoras el conflicto y cambias de tema."
                ),
                0, // Respuesta correcta: a
                "Mediar con calma y proponer un diálogo constructivo respeta a todos y fomenta la colaboración."));
    }




    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadFormalCommQuestions() {
        questionList = new ArrayList<>();

        // Pregunta
        questionList.add(new Question("¿Cuál es la estructura correcta de un email oficial?",
                Arrays.asList(
                        "Asunto, saludo formal, texto breve, sin firma.",
                        "Sin asunto, texto directo, emojis y cierre casual.",
                        "Asunto claro, saludo formal, cuerpo estructurado, cierre respetuoso, firma.",
                        "Asunto largo, texto sin saludo, firma con apodo."
                ),
                2, // Respuesta correcta: c
                "Un email oficial debe tener un asunto claro, un saludo formal, un cuerpo organizado y un cierre profesional para reflejar seriedad."));

        // Actividad 1: Redactar un Email Social Formal (Básico)
        questionList.add(new Question("Debes invitar a un profesor a un evento estudiantil formal. ¿Cuál es la estructura más adecuada para el email?",
                Arrays.asList(
                        "Asunto: Evento. Cuerpo: Hola, lo invito asistir al evento el viernes, va a estar bueno. Saludos.",
                        "Asunto: Invitación al Evento Estudiantil. Cuerpo: Estimado/a Prof. [Apellido], Es un placer invitarlo/a...",
                        "Asunto: VIENE AL EVENTO? Cuerpo: Necesitamos que venga al evento, díganos si puede.",
                        "Asunto: Hola. Cuerpo: ¿Quiere venir a nuestro evento? Es el viernes."
                ),
                1, // Respuesta correcta: b
                "Un email formal incluye un asunto claro, un saludo respetuoso, un cuerpo conciso y un cierre profesional, lo que aumenta la credibilidad."));

        // Actividad 2: Carta Profesional para una Beca Técnica
        questionList.add(new Question("Escribes una carta para solicitar una beca técnica en una universidad. ¿Qué estructura refleja mejor el protocolo formal?",
                Arrays.asList(
                        "Hola, quiero la beca porque estudio mucho y la necesito. Gracias.",
                        "Querido/a [Nombre], La beca me ayudaría mucho, por favor tómeme en cuenta.",
                        "Buenas tardes, necesito la beca, ¿cómo la consigo? Aquí van mis notas.",
                        "Estimado/a [Nombre del Comité], Me dirijo a usted(es) para solicitar la beca técnica..."
                ),
                3, // Respuesta correcta: d
                "Una carta formal debe incluir un saludo adecuado, una introducción clara, detalles relevantes y un cierre respetuoso para proyectar profesionalismo."));

        // Actividad 3: Protocolo en un Informe Técnico
        questionList.add(new Question("Redactas un informe técnico para un proyecto de ingeniería. ¿Qué elementos debe incluir para cumplir con el protocolo formal?",
                Arrays.asList(
                        "Título, introducción , resultados sin gráficos y referencias.",
                        "Portada, índice, introducción, metodología, resultados con gráficos, conclusiones y referencias.",
                        "Portada, introducción, resultados y conclusiones para ahorrar tiempo.",
                        "Título y texto general sin estructura definida."
                ),
                1, // Respuesta correcta: b
                "Un informe técnico formal debe seguir una estructura clara con secciones definidas y referencias para garantizar credibilidad y claridad."));
    }



    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadNetworkingQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Intercambio de Tarjetas en un Evento Social
        questionList.add(new Question("En un evento social, conoces a un profesional y quieres intercambiar tarjetas de contacto. ¿Cómo lo haces correctamente?",
                Arrays.asList(
                        "Te presentas, ofreces tu tarjeta con ambas manos y lees la suya antes de guardarla.",
                        "Le das tu tarjeta, te presentas y hablas con otros al mismo tiempo.",
                        "Le pasas tu tarjeta rápidamente y pides la suya.",
                        "No das tarjeta, solo pides la suya para contactarlo después."
                ),
                0, // Respuesta correcta: a
                "Presentarte y ofrecer la tarjeta con ambas manos muestra respeto; leer la tarjeta recibida demuestra interés."));

        // Actividad 2: Networking en una Feria Tecnológica
        questionList.add(new Question("En una feria tecnológica, quieres iniciar una conversación con un reclutador. ¿Cómo lo abordas?",
                Arrays.asList(
                        "“Oye, ¿tienen trabajos disponibles?”",
                        "“Dame tu contacto, quiero un trabajo.”",
                        "“Hola, soy [Nombre], estudiante de [Carrera]. Me interesa su empresa. ¿Puedo saber más sobre las oportunidades?”",
                        "Esperas a que el reclutador te hable primero."
                ),
                2, // Respuesta correcta: c
                "Una presentación clara y un interés genuino abren la conversación profesionalmente y crean una buena impresión."));

        // Actividad 3: Seguimiento Post-evento
        questionList.add(new Question("Después de una conferencia, quieres hacer seguimiento con un contacto que conociste. ¿Qué haces?",
                Arrays.asList(
                        "Le envías un mensaje diciendo: “Hola, nos conocimos, ¿cuándo hablamos?”",
                        "Le envías un email: “Estimado/a [Nombre], Fue un placer conocerlo/a en [Evento]. Me gustaría discutir [Tema]. ¿Podríamos coordinar una llamada?”",
                        "Lo llamas directamente sin previo aviso.",
                        "No haces seguimiento para no parecer insistente."
                ),
                1, // Respuesta correcta: b
                "Un email formal que referencia el evento y propone un próximo paso refuerza la conexión profesionalmente."));

        // Actividad 4: Protocolo para Tarjetas de Contacto
        questionList.add(new Question("¿Cuál es el protocolo correcto al recibir una tarjeta de contacto?",
                Arrays.asList(
                        "Guardarla inmediatamente y agradecer al contacto.",
                        "Leerla brevemente y agradecer al contacto.",
                        "Pedir otra tarjeta por si la pierdes.",
                        "Dejarla en la mesa para no distraerte."
                ),
                1, // Respuesta correcta: b
                "Leer la tarjeta y agradecer muestra interés y respeto por el contacto."));

        // Actividad 5: Iniciar una Conversación en Networking
        questionList.add(new Question("¿Cómo inicias una conversación en un evento de networking?",
                Arrays.asList(
                        "“Hola, ¿qué tal? ¿que te trajo por aquí?”",
                        "“Hola, soy [Nombre]. ¿Qué te trajo a este evento?”",
                        "“¿Tienes un trabajo para mí?”",
                        "“Vi tu empresa en línea, cuéntame más.”"
                ),
                1, // Respuesta correcta: b
                "Una presentación personal y una pregunta abierta fomentan una conversación natural y profesional."));

        // Actividad 8: Preguntas en Networking
        questionList.add(new Question("¿Qué pregunta es mejor para conectar con un profesional en un evento?",
                Arrays.asList(
                        "“¿Cuánto ganas en tu trabajo?”",
                        "“¿Puedes darme un empleo?”",
                        "“¿Qué te apasiona de tu rol en [Empresa]?”",
                        "“¿Cuánto tiempo llevas aquí?”"
                ),
                1, // Respuesta correcta: b (Según tu texto, aunque la explicación corresponde a 'c')
                "Una pregunta sobre intereses profesionales fomenta una conexión genuina."));
    }
    // Este método va DENTRO de tu clase QuizActivity.java

    private void loadCulturalProtocolQuestions() {
        questionList = new ArrayList<>();

        // Actividad 1: Protocolo en una Ceremonia
        questionList.add(new Question("Asistes a una ceremonia tradicional boliviana, como un homenaje a la Pachamama. ¿Qué comportamiento refleja respeto por la cultura?",
                Arrays.asList(
                        "Participar en el ritual sin preguntar, asumiendo que está permitido.",
                        "Observar respetuosamente y participar solo si te invitan, siguiendo las instrucciones.",
                        "Tomar fotos y compartirlas en redes sociales durante el evento.",
                        "Hablar en voz alta para mostrar entusiasmo."
                ),
                1, // Respuesta correcta: b
                "Observar y participar solo con invitación respeta las tradiciones y muestra sensibilidad cultural."));

        // Actividad 2: Reunión Internacional Técnica (Intermedio)
        questionList.add(new Question("En una reunión técnica con colegas de Japón, notas que hacen una reverencia al saludar. ¿Cómo respondes para mostrar respeto?",
                Arrays.asList(
                        "Devuelves una reverencia ligera y te presentas formalmente.",
                        "Haces un apretón de manos para mantener tu estilo.",
                        "Ignoras el gesto y comienzas la reunión.",
                        "Haces una broma sobre la reverencia para romper el hielo."
                ),
                0, // Respuesta correcta: a
                "Imitar respetuosamente el gesto cultural (reverencia) muestra adaptabilidad y sensibilidad."));

        // Actividad 3: Adaptación a Costumbres Internacionales (Avanzado)
        questionList.add(new Question("En un intercambio estudiantil en India, te invitan a una cena familiar. ¿Cómo te adaptas a las costumbres locales?",
                Arrays.asList(
                        "Comes con cubiertos para mantener tu comodidad.",
                        "Observas si comen con las manos, usas la mano derecha y sigues su ejemplo.",
                        "Pides comida diferente si no te gusta la ofrecida.",
                        "Evitas comer para no cometer errores."
                ),
                1, // Respuesta correcta: b
                "Adaptarte a costumbres locales, como comer con la mano derecha, muestra respeto y apertura cultural."));

        // Actividad 4: Gestos Culturales
        questionList.add(new Question("En una reunión con colegas árabes, ¿qué gesto debes evitar para no ofender?",
                Arrays.asList(
                        "Mostrar la palma de la mano abierta.",
                        "Hacer contacto visual prolongado.",
                        "Mostrar la suela de los zapatos al sentarte.",
                        "Dar un apretón de manos firme."
                ),
                2, // Respuesta correcta: c
                "Mostrar la suela de los zapatos se considera irrespetuoso en muchas culturas árabes."));

        // Actividad 5: Quiz Dinámico - Normas de Hospitalidad
        questionList.add(new Question("En una visita a una casa en Corea del Sur, ¿qué haces al entrar?",
                Arrays.asList(
                        "Mantienes los zapatos puestos para no ensuciar tus calcetines.",
                        "Te quitas los zapatos y aceptas zapatillas de casa si las ofrecen.",
                        "Preguntas si puedes dejar los zapatos puestos.",
                        "Ignoras la entrada y pasas directamente al salón."
                ),
                1, // Respuesta correcta: b
                "Quitarse los zapatos es una norma de hospitalidad en Corea, mostrando respeto por el hogar."));

        // Actividad 6: Regalos en Contextos Culturales
        questionList.add(new Question("Al visitar a un colega en China, ¿qué consideras al dar un regalo?",
                Arrays.asList(
                        "Regalas un reloj para mostrar aprecio por el tiempo.",
                        "Envuelves el regalo en papel rojo y lo entregas con ambas manos.",
                        "Das un regalo caro para impresionar.",
                        "No das regalos para evitar malentendidos."
                ),
                1, // Respuesta correcta: b
                "En China, el papel rojo simboliza suerte, y entregar con ambas manos muestra respeto."));
    }
    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsInitialized = true;
            setupTtsListener();
            int result = textToSpeech.setLanguage(new Locale("es", "ES"));
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                startQuiz();
            } else {
                speakIntro(introText.getText().toString());
            }
        } else {
            startQuiz();
        }
    }

    private void setupTtsListener() {
        textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override
            public void onStart(String utteranceId) {}
            @Override
            public void onError(String utteranceId) {}
            @Override
            public void onDone(String utteranceId) {
                if ("INTRO_ID".equals(utteranceId)) {
                    runOnUiThread(() -> startQuiz());
                } else if ("FEEDBACK_ID".equals(utteranceId)) {
                    runOnUiThread(() -> new Handler(Looper.getMainLooper()).postDelayed(
                            QuizActivity.this::moveToNextQuestion, 1500));
                }
            }
        });
    }

    private void speakIntro(String text) {
        Bundle params = new Bundle();
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "INTRO_ID");
        textToSpeech.speak(text + " ¡Comencemos!", TextToSpeech.QUEUE_FLUSH, params, "INTRO_ID");
    }

    private void startQuiz() {
        introLayout.setVisibility(View.GONE);
        quizLayout.setVisibility(View.VISIBLE);
        displayQuestion();
        for (int i = 0; i < optionButtons.size(); i++) {
            final int optionIndex = i;
            optionButtons.get(i).setOnClickListener(v -> {
                if (!answerChecked) {
                    checkAnswer(optionIndex);
                }
            });
        }
    }

    private void checkAnswer(int selectedOptionIndex) {
        answerChecked = true;
        Question currentQuestion = questionList.get(currentQuestionIndex);
        int correctIndex = currentQuestion.getCorrectAnswerIndex();

        if (selectedOptionIndex == correctIndex) {
            score++;
            optionButtons.get(selectedOptionIndex).setBackgroundColor(Color.GREEN);
            new Handler(Looper.getMainLooper()).postDelayed(this::moveToNextQuestion, 1500);
        } else {
            incorrectAnswers.add(currentQuestion);
            optionButtons.get(selectedOptionIndex).setBackgroundColor(Color.RED);
            optionButtons.get(correctIndex).setBackgroundColor(Color.GREEN);
            speakFeedback(currentQuestion.getFeedback());
        }
    }


    private void speakFeedback(String text) {
        if (isTtsInitialized) {
            Bundle params = new Bundle();
            params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "FEEDBACK_ID");
            textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, params, "FEEDBACK_ID");
        }
    }

    private void moveToNextQuestion() {
        currentQuestionIndex++;
        displayQuestion();
    }

    private void displayQuestion() {
        answerChecked = false;
        for (Button btn : optionButtons) {
            btn.setBackgroundColor(Color.parseColor("#008f39"));
        }
        if (currentQuestionIndex < questionList.size()) {
            Question currentQuestion = questionList.get(currentQuestionIndex);
            questionCounterText.setText("Pregunta " + (currentQuestionIndex + 1) + " de " + questionList.size());
            questionText.setText(currentQuestion.getQuestionText());
            List<String> options = currentQuestion.getOptions();
            for (int i = 0; i < optionButtons.size(); i++) {
                if (i < options.size()) {
                    optionButtons.get(i).setVisibility(View.VISIBLE);
                    optionButtons.get(i).setText(options.get(i));
                } else {
                    optionButtons.get(i).setVisibility(View.GONE);
                }
            }
        } else {
            finishQuiz();
        }
    }

    private void finishQuiz() {
        // Hemos eliminado el 'if' que comprobaba el quiz.
        // Ahora, sin importar qué cuestionario sea, SIEMPRE se ejecutará este código.

        Intent intent = new Intent(QuizActivity.this, ResultsActivity.class);

        // Pasamos los datos de siempre a la pantalla de resultados
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL_QUESTIONS", questionList.size());
        intent.putExtra("INCORRECT_ANSWERS", incorrectAnswers);
        intent.putExtra("QUIZ_ID", getIntent().getStringExtra("QUIZ_ID"));

        startActivity(intent);
        finish(); // Cerramos la actividad del quiz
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