package com.example.proj_calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText etHours, etRate;
    private TextView tvGross, tvNet;

    private static final double SUPER_RATE = 0.08; // 8%
    private final DecimalFormat moneyFormat = new DecimalFormat("$0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI components
        etHours = findViewById(R.id.etHours);
        etRate = findViewById(R.id.etRate);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        tvGross = findViewById(R.id.tvGross);
        tvNet = findViewById(R.id.tvNet);

        btnCalculate.setOnClickListener(view -> calculatePayroll());
    }

    private void calculatePayroll() {
        String hoursStr = etHours.getText().toString().trim();
        String rateStr = etRate.getText().toString().trim();

        // Basic validation
        if (hoursStr.isEmpty() || rateStr.isEmpty()) {
            Toast.makeText(this, "Please enter both Hours Worked and Hourly Rate.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double hours = Double.parseDouble(hoursStr);
            double rate = Double.parseDouble(rateStr);

            if (hours < 0 || rate < 0) {
                Toast.makeText(this, "Values cannot be negative.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculations
            double grossPay = hours * rate;
            double superDeduction = SUPER_RATE * grossPay;
            double netPay = grossPay - superDeduction;

            // Display results
            tvGross.setText("Gross Pay: " + moneyFormat.format(grossPay));
            tvNet.setText("Net Pay: " + moneyFormat.format(netPay));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format. Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }
}
