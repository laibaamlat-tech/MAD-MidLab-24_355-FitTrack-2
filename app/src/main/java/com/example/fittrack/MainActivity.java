package com.example.fittrack;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etAge, etHeight, etWeight, etWater;
    Spinner spinnerActivity;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        etWater = findViewById(R.id.etWater);
        spinnerActivity = findViewById(R.id.spinnerActivity);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.activity_levels, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerActivity.setAdapter(adapter);

        btnCalculate.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String ageS = etAge.getText().toString().trim();
            String heightS = etHeight.getText().toString().trim();
            String weightS = etWeight.getText().toString().trim();
            String waterS = etWater.getText().toString().trim();

            if (name.isEmpty() || ageS.isEmpty() || heightS.isEmpty() || weightS.isEmpty() || waterS.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int age = Integer.parseInt(ageS);
                double heightCm = Double.parseDouble(heightS);
                double weight = Double.parseDouble(weightS);
                double waterGlasses = Double.parseDouble(waterS);

                double heightM = heightCm / 100.0;
                double bmi = weight / (heightM * heightM);

                String category;
                if (bmi < 18.5) category = "Underweight";
                else if (bmi < 25) category = "Normal";
                else if (bmi < 30) category = "Overweight";
                else category = "Obese";

                double bmr = (10 * weight) + (6.25 * heightCm) - (5 * age) + 5;
                String activity = spinnerActivity.getSelectedItem().toString();
                double factor = 1.2;
                if (activity.equals("Moderate")) factor = 1.55;
                if (activity.equals("High")) factor = 1.9;
                double calories = bmr * factor;

                double waterNeeded = weight * 35.0 / 1000.0;

                String result = "Hello " + name + "\n\n"
                        + "BMI: " + String.format("%.1f", bmi) + " (" + category + ")\n"
                        + "Daily Calories: " + (int) calories + " kcal\n"
                        + "Water Needed: " + String.format("%.1f", waterNeeded) + " Litres\n"
                        + "You Drink: " + waterGlasses + " Glasses";

                tvResult.setText(result);
                tvResult.setVisibility(TextView.VISIBLE);

            } catch (Exception e) {
                Toast.makeText(this, "Enter valid numbers", Toast.LENGTH_SHORT).show();
            }
        });
    }
}