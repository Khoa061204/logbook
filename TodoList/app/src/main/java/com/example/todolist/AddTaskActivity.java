package com.example.todolist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Date;

public class AddTaskActivity extends AppCompatActivity {
    private EditText editTextName;
    private DatePicker datePicker;
    private EditText editTextDescription;
    private Button buttonAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        editTextName = findViewById(R.id.editTextName);
        datePicker = findViewById(R.id.datePicker);
        editTextDescription = findViewById(R.id.editTextDescription);
        buttonAdd = findViewById(R.id.buttonAdd);

        // Set minimum date to today
        datePicker.setMinDate(System.currentTimeMillis() - 1000);

        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    createTask();
                }
            }
        });
    }

    private boolean validateInput() {
        if (editTextName.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Please enter a task name", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void createTask() {
        String name = editTextName.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();

        Calendar calendar = Calendar.getInstance();
        calendar.set(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth());
        Date deadline = calendar.getTime();

        Task newTask = new Task(name, deadline, description);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("task", newTask);
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}