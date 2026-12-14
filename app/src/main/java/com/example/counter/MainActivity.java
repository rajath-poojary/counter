package com.example.counter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtCounter;
    Button btnStart, btnStop;

    int counter = 0;

    Handler handler = new Handler(Looper.getMainLooper());

    boolean isRunning = false;

    Runnable runnable = new Runnable() {
        @Override
        public void run() {

            counter++;

            txtCounter.setText(String.valueOf(counter));

            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtCounter = findViewById(R.id.txtCounter);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);

        // Start Button
        btnStart.setOnClickListener(v -> {

            if (!isRunning) {

                isRunning = true;

                handler.postDelayed(runnable, 1000);
            }
        });

        // Stop Button
        btnStop.setOnClickListener(v -> {

            if (isRunning) {

                isRunning = false;

                handler.removeCallbacks(runnable);
            }
        });
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(runnable);
        super.onDestroy();
    }
}
