package com.example.czcionka;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] quotes = {"Dzień dobry", "Good morning", "Buenos dias"};
    private int quoteIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView sizeText = findViewById(R.id.sizeText);
        TextView quoteText = findViewById(R.id.quoteText);
        SeekBar sizeSeekBar = findViewById(R.id.sizeSeekBar);
        Button nextButton = findViewById(R.id.nextButton);

        sizeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                sizeText.setText("Rozmiar: " + progress);
                quoteText.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        nextButton.setOnClickListener(view -> {
            quoteIndex = (quoteIndex + 1) % quotes.length;
            quoteText.setText(quotes[quoteIndex]);
        });
    }
}
