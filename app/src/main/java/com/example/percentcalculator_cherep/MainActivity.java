package com.example.percentcalculator_cherep;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etNumber = findViewById(R.id.etNumber);
        EditText etPercent = findViewById(R.id.etPercent);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        TextView tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {
            String numStr = etNumber.getText().toString();
            String percStr = etPercent.getText().toString();

            if (!numStr.isEmpty() && !percStr.isEmpty()) {
                double number = Double.parseDouble(numStr);
                double percent = Double.parseDouble(percStr);
                double result = number * percent / 100.0;
                tvResult.setText("Результат: " + result);
            } else {
                Toast.makeText(this, "Введіть коректні числа", Toast.LENGTH_SHORT).show();
            }
        });
    }
}