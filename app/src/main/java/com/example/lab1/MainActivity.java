package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Логіка для кола
        EditText radiusInput = findViewById(R.id.radiusInput);
        Button calculateBtn = findViewById(R.id.calculateBtn);
        TextView resultText = findViewById(R.id.resultText);

        calculateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String radiusStr = radiusInput.getText().toString();
                if (!radiusStr.isEmpty()) {
                    double radius = Double.parseDouble(radiusStr);
                    double area = Math.PI * radius * radius;
                    resultText.setText("Результат кола: " + String.format("%.2f", area));
                } else {
                    resultText.setText("Будь ласка, введіть радіус");
                }
            }
        });

        // Логіка для квадрата
        EditText sideInput = findViewById(R.id.sideInput);
        Button calculateSquareBtn = findViewById(R.id.calculateSquareBtn);
        TextView squareResultText = findViewById(R.id.squareResultText);

        calculateSquareBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sideStr = sideInput.getText().toString();
                if (!sideStr.isEmpty()) {
                    double side = Double.parseDouble(sideStr);
                    double area = side * side;
                    squareResultText.setText("Результат квадрата: " + String.format("%.2f", area));
                } else {
                    squareResultText.setText("Будь ласка, введіть сторону");
                }
            }
        });
    }
}