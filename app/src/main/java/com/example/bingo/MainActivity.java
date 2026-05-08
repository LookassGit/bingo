package com.example.bingo;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private TextView randomNumber;
    private Button button1, button2, button3, button4, button5;

    int trafione = 0;
    int wylosowaneLiczbyCount = 0;
    int losowyNumer, doTrafienia1, doTrafienia2, doTrafienia3, doTrafienia4, doTrafienia5;
    Random random = new Random();

    boolean clicked1 = false, clicked2 = false, clicked3 = false, clicked4 = false, clicked5 = false;
    boolean wasDrawn1 = false, wasDrawn2 = false, wasDrawn3 = false, wasDrawn4 = false, wasDrawn5 = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        randomNumber = findViewById(R.id.RandomNumber);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        List<Integer> pulaLiczb = new ArrayList<>();
        for (int i = 1; i <= 10; i++) pulaLiczb.add(i);
        Collections.shuffle(pulaLiczb);

        doTrafienia1 = pulaLiczb.get(0);
        doTrafienia2 = pulaLiczb.get(1);
        doTrafienia3 = pulaLiczb.get(2);
        doTrafienia4 = pulaLiczb.get(3);
        doTrafienia5 = pulaLiczb.get(4);

        button1.setText(String.valueOf(doTrafienia1));
        button2.setText(String.valueOf(doTrafienia2));
        button3.setText(String.valueOf(doTrafienia3));
        button4.setText(String.valueOf(doTrafienia4));
        button5.setText(String.valueOf(doTrafienia5));

        Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                checkIfMissed();

                if (wylosowaneLiczbyCount < 5) {
                    losowyNumer = random.nextInt(10) + 1;
                    randomNumber.setText(String.valueOf(losowyNumer));

                    markAsDrawn(losowyNumer);

                    handler.postDelayed(this, 2000);
                } else {
                    randomNumber.setTextSize(60);
                    randomNumber.setText("koniec, trafiono "+ trafione + "/5");
                    handler.removeCallbacks(this);
                }
            }
        };
        handler.post(runnable);

        button1.setOnClickListener(v -> handleButtonClick(1));
        button2.setOnClickListener(v -> handleButtonClick(2));
        button3.setOnClickListener(v -> handleButtonClick(3));
        button4.setOnClickListener(v -> handleButtonClick(4));
        button5.setOnClickListener(v -> handleButtonClick(5));
    }

    private void markAsDrawn(int numer) {
        if (numer == doTrafienia1 && !wasDrawn1) { wasDrawn1 = true; wylosowaneLiczbyCount++; }
        if (numer == doTrafienia2 && !wasDrawn2) { wasDrawn2 = true; wylosowaneLiczbyCount++; }
        if (numer == doTrafienia3 && !wasDrawn3) { wasDrawn3 = true; wylosowaneLiczbyCount++; }
        if (numer == doTrafienia4 && !wasDrawn4) { wasDrawn4 = true; wylosowaneLiczbyCount++; }
        if (numer == doTrafienia5 && !wasDrawn5) { wasDrawn5 = true; wylosowaneLiczbyCount++; }
    }

    private void checkIfMissed() {
        if (wasDrawn1 && !clicked1) button1.setBackgroundColor(Color.RED);
        if (wasDrawn2 && !clicked2) button2.setBackgroundColor(Color.RED);
        if (wasDrawn3 && !clicked3) button3.setBackgroundColor(Color.RED);
        if (wasDrawn4 && !clicked4) button4.setBackgroundColor(Color.RED);
        if (wasDrawn5 && !clicked5) button5.setBackgroundColor(Color.RED);
    }

    private void handleButtonClick(int btnIdx) {
        if (btnIdx == 1 && losowyNumer == doTrafienia1 && !clicked1) {
            clicked1 = true;
            trafione++;
            button1.setBackgroundColor(Color.GREEN);
        } else if (btnIdx == 2 && losowyNumer == doTrafienia2 && !clicked2) {
            clicked2 = true;
            trafione++;
            button2.setBackgroundColor(Color.GREEN);
        } else if (btnIdx == 3 && losowyNumer == doTrafienia3 && !clicked3) {
            clicked3 = true;
            trafione++;
            button3.setBackgroundColor(Color.GREEN);
        } else if (btnIdx == 4 && losowyNumer == doTrafienia4 && !clicked4) {
            clicked4 = true;
            trafione++;
            button4.setBackgroundColor(Color.GREEN);
        } else if (btnIdx == 5 && losowyNumer == doTrafienia5 && !clicked5) {
            clicked5 = true;
            trafione++;
            button5.setBackgroundColor(Color.GREEN);
        }
    }
}
