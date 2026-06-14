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

        // Логіка для прямокутника
        EditText widthInput = findViewById(R.id.widthInput);
        EditText heightInput = findViewById(R.id.heightInput);
        Button calculateRectBtn = findViewById(R.id.calculateRectBtn);
        TextView rectResultText = findViewById(R.id.rectResultText);

        calculateRectBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String widthStr = widthInput.getText().toString();
                String heightStr = heightInput.getText().toString();
                if (!widthStr.isEmpty() && !heightStr.isEmpty()) {
                    double width = Double.parseDouble(widthStr);
                    double height = Double.parseDouble(heightStr);
                    double area = width * height;
                    rectResultText.setText("Результат прямокутника: " + String.format("%.2f", area));
                } else {
                    rectResultText.setText("Будь ласка, введіть ширину та довжину");
                }
            }
        });

        // Логіка для трикутника
        EditText baseInput = findViewById(R.id.baseInput);
        EditText triangleHeightInput = findViewById(R.id.triangleHeightInput);
        Button calculateTriangleBtn = findViewById(R.id.calculateTriangleBtn);
        TextView triangleResultText = findViewById(R.id.triangleResultText);

        calculateTriangleBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String baseStr = baseInput.getText().toString();
                String heightStr = triangleHeightInput.getText().toString();
                if (!baseStr.isEmpty() && !heightStr.isEmpty()) {
                    double base = Double.parseDouble(baseStr);
                    double height = Double.parseDouble(heightStr);
                    double area = 0.5 * base * height;
                    triangleResultText.setText("Результат трикутника: " + String.format("%.2f", area));
                } else {
                    triangleResultText.setText("Будь ласка, введіть основу та висоту");
                }
            }
        });
    }
}