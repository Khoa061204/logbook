package com.example.unitconverter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText inputValue;
    private TextView outputValue;
    private Spinner inputUnit;
    private Spinner outputUnit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        inputValue = findViewById(R.id.input_value);
        outputValue = findViewById(R.id.output_value);
        inputUnit = findViewById(R.id.input_unit);
        outputUnit = findViewById(R.id.output_unit);

        // Set up spinners
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.length_units, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        inputUnit.setAdapter(adapter);
        outputUnit.setAdapter(adapter);

        // Set default values
        inputValue.setText("1");
        outputUnit.setSelection(1); // Select Mile by default

        // Set up listeners
        inputValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                convert();
            }
        });

        inputUnit.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                convert();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        outputUnit.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                convert();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void convert() {
        try {
            String input = inputValue.getText().toString();
            if (input.isEmpty()) {
                outputValue.setText("0");
                return;
            }

            double value = Double.parseDouble(input);
            String fromUnit = inputUnit.getSelectedItem().toString();
            String toUnit = outputUnit.getSelectedItem().toString();

            // Convert to meters first
            double meters = toMeters(value, fromUnit);
            // Then convert from meters to target unit
            double result = fromMeters(meters, toUnit);

            outputValue.setText(String.format("%.8f", result));
        } catch (NumberFormatException e) {
            outputValue.setText("0");
        }
    }

    private double toMeters(double value, String fromUnit) {
        switch (fromUnit) {
            case "Metre":
                return value;
            case "Mile":
                return value * 1609.344;
            case "Kilometer":
                return value * 1000;
            case "Centimeter":
                return value * 0.01;
            case "Millimeter":
                return value * 0.001;
            default:
                return value;
        }
    }

    private double fromMeters(double meters, String toUnit) {
        switch (toUnit) {
            case "Metre":
                return meters;
            case "Mile":
                return meters / 1609.344;
            case "Kilometer":
                return meters / 1000;
            case "Centimeter":
                return meters / 0.01;
            case "Millimeter":
                return meters / 0.001;
            default:
                return meters;
        }
    }
}