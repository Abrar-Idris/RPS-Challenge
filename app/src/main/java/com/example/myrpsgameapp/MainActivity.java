package com.example.myrpsgameapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.View;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button btnRock, btnPaper, btnScissors;
    TextView tvResult, tvScore;

    int playerScore = 0, computerScore = 0;
    String[] choices = {"Rock", "Paper", "Scissors"};
    Random random = new Random();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnRock = findViewById(R.id.btn_rock);
        btnPaper = findViewById(R.id.btn_paper);
        btnScissors = findViewById(R.id.btn_scissors);

        tvResult = findViewById(R.id.tv_result);
        tvScore = findViewById(R.id.tv_score);

        btnRock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playGame("Rock");
            }
        });

        btnPaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playGame("paper");
            }
        });

        btnScissors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playGame("Scissors");
            }
        });
    }

    private void playGame(String playerChoice) {
        String computerChoice = choices[random.nextInt(3)];
        String result;

        if (playerChoice.equals(computerChoice)) {
            result = "Draw! Both chose " + playerChoice;
        } else if (
                (playerChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                        (playerChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                        (playerChoice.equals("Scissors") && computerChoice.equals("Paper"))
        ) {
            result = "You Win! " + playerChoice + " beats " + computerChoice;
            playerScore++;
        } else {
            result = "You Lose! " + computerChoice + " beats " + playerChoice;
            computerScore++;
        }
        tvResult.setText(result);
        tvScore.setText("Score: " + playerScore + " - " + computerScore);

    }
}