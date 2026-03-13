package com.example.quizgame2026;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView txtQuestion, txtTimer, txtNumber;
    ProgressBar progressBar;
    Button btn1, btn2, btn3, btn4, btnSubmit, btnNext;

    ArrayList<Question> questions = new ArrayList<>();
    int currentIndex = 0;
    int score = 0;
    int selectedOption = -1;

    CountDownTimer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // INIT
        txtQuestion = findViewById(R.id.txtQuestion);
        txtTimer = findViewById(R.id.txtTimer);
        txtNumber = findViewById(R.id.txtNumber);
        progressBar = findViewById(R.id.progressBar);

        btn1 = findViewById(R.id.option1Button);
        btn2 = findViewById(R.id.option2Button);
        btn3 = findViewById(R.id.option3Button);
        btn4 = findViewById(R.id.option4Button);

        btnSubmit = findViewById(R.id.btnSubmit);
        btnNext = findViewById(R.id.btnNext);

        loadQuestions();
        showQuestion();

        btnSubmit.setOnClickListener(v -> checkAnswer());
        btnNext.setOnClickListener(v -> nextQuestion());
    }

    void loadQuestions() {
        questions.add(new Question(
                "Android qaysi til bilan yoziladi?",
                new String[]{"Python", "Java", "PHP", "Swift"},
                1
        ));

        questions.add(new Question(
                "HTML nimani anglatadi?",
                new String[]{
                        "Hyper Text Markup Language",
                        "High Text Machine Language",
                        "Hyperlinks Text Mark Language",
                        "None"
                },
                0
        ));
    }

    void showQuestion() {
        resetButtons();
        Question q = questions.get(currentIndex);

        txtQuestion.setText(q.getQuestion());
        txtNumber.setText("Question " + (currentIndex + 1) + "/" + questions.size());

        btn1.setText(q.getOptions()[0]);
        btn2.setText(q.getOptions()[1]);
        btn3.setText(q.getOptions()[2]);
        btn4.setText(q.getOptions()[3]);

        startTimer();
    }

    void startTimer() {
        progressBar.setMax(30);
        progressBar.setProgress(30);

        timer = new CountDownTimer(30000, 1000) {
            int time = 30;

            @Override
            public void onTick(long millisUntilFinished) {
                txtTimer.setText(time + "s");
                progressBar.setProgress(time);
                time--;
            }

            @Override
            public void onFinish() {
                checkAnswer();
            }
        }.start();
    }

    public void optionClick(View view) {
        resetButtons();

        if (view.getId() == R.id.option1Button) selectedOption = 0;
        else if (view.getId() == R.id.option2Button) selectedOption = 1;
        else if (view.getId() == R.id.option3Button) selectedOption = 2;
        else if (view.getId() == R.id.option4Button) selectedOption = 3;

        view.setBackgroundResource(R.drawable.option_selected);
    }

    void checkAnswer() {
        timer.cancel();

        if (selectedOption == questions.get(currentIndex).getCorrectIndex()) {
            score++;
        }

        btnSubmit.setVisibility(View.GONE);
        btnNext.setVisibility(View.VISIBLE);
    }

    void nextQuestion() {
        currentIndex++;
        if (currentIndex < questions.size()) {
            btnSubmit.setVisibility(View.VISIBLE);
            btnNext.setVisibility(View.GONE);
            showQuestion();
        } else {
            Toast.makeText(this, "Score: " + score, Toast.LENGTH_LONG).show();
        }
    }

    void resetButtons() {
        btn1.setBackgroundResource(R.drawable.option_default);
        btn2.setBackgroundResource(R.drawable.option_default);
        btn3.setBackgroundResource(R.drawable.option_default);
        btn4.setBackgroundResource(R.drawable.option_default);
        selectedOption = -1;
    }
}
