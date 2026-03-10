package com.example.background_change;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);

        Button redButton = findViewById(R.id.red_button);
        Button greenButton = findViewById(R.id.green_button);
        Button blueButton = findViewById(R.id.blue_button);
        Button image1Button = findViewById(R.id.image1_button);
        Button image2Button = findViewById(R.id.image2_button);
        Button image3Button = findViewById(R.id.image3_button);

        // Lambda Click Listeners

        redButton.setOnClickListener(v ->
                mainLayout.setBackgroundColor(Color.RED));

        greenButton.setOnClickListener(v ->
                mainLayout.setBackgroundColor(Color.GREEN));

        blueButton.setOnClickListener(v ->
                mainLayout.setBackgroundColor(Color.BLUE));

        image1Button.setOnClickListener(v ->
                mainLayout.setBackground(
                        ContextCompat.getDrawable(this, R.drawable.image1)));

        image2Button.setOnClickListener(v ->
                mainLayout.setBackground(
                        ContextCompat.getDrawable(this, R.drawable.image2)));

        image3Button.setOnClickListener(v ->
                mainLayout.setBackground(
                        ContextCompat.getDrawable(this, R.drawable.image3)));
    }
}
