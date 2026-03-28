package com.example.ex3_102;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI elements
        Spinner shapeSpinner = findViewById(R.id.shapeSpinner);
        Spinner colorSpinner = findViewById(R.id.colorSpinner);
        Button drawButton = findViewById(R.id.drawButton);

        // Spinner values
        String[] shapes = {"Circle", "Square", "Rectangle", "Triangle"};
        ArrayAdapter<String> shapeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, shapes);
        shapeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        shapeSpinner.setAdapter(shapeAdapter);

        String[] colors = {"Blue", "Red", "Green", "Yellow", "Black"};
        ArrayAdapter<String> colorAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, colors);
        colorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        colorSpinner.setAdapter(colorAdapter);

        // Button click
        drawButton.setOnClickListener(v -> {
            String selectedShape = shapeSpinner.getSelectedItem().toString();
            String selectedColor = colorSpinner.getSelectedItem().toString();

            // Pass data to ResultActivity
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("SHAPE_TYPE", selectedShape);
            intent.putExtra("SHAPE_COLOR", selectedColor);
            startActivity(intent);
        });
    }
}