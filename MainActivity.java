package com.example.simple_calc;

import android.view.View;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Declare and initialize the views
        EditText edittext1 = findViewById(R.id.edittext1);
        EditText edittext2 = findViewById(R.id.edittext2);
        RadioGroup radioGroup = findViewById(R.id.radioGroup);
        RadioButton add = findViewById(R.id.add);
        RadioButton subtract = findViewById(R.id.subtract);
        RadioButton multiply = findViewById(R.id.multiply);
        RadioButton divide = findViewById(R.id.divide);
        Button bttnCalc = findViewById(R.id.bttnCalc);
        Button bttnClear = findViewById(R.id.bttnClear);
        TextView displayResult = findViewById(R.id.displayResult);


        // Set up the calculation button
        bttnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String num1Text = edittext1.getText().toString();
                String num2Text = edittext2.getText().toString();

                if (num1Text.isEmpty() || num2Text.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Convert input to double
                double num1 = Double.parseDouble(num1Text);
                double num2 = Double.parseDouble(num2Text);

                // Get the selected operation
                int operation = radioGroup.getCheckedRadioButtonId();
                double result = 0;

                if (operation == R.id.add) {
                    result = num1 + num2;
                } else if (operation == R.id.subtract) {
                    result = num1 - num2;
                } else if (operation == R.id.multiply) {
                    result = num1 * num2;
                } else if (operation == R.id.divide) {
                    // Handle division by zero
                    if (num2 == 0) {
                        Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = num1 / num2;
                } else {
                    Toast.makeText(MainActivity.this, "Please select an operation", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Display the result
                displayResult.setText("Result: " + result);
            }
        });

        // Set up the clear button
        bttnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Clear all fields
                edittext1.setText("");
                edittext2.setText("");
                displayResult.setText("");
            }
        });
    }
}
