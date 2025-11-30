package com.example.aplicacionactividad1.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aplicacionactividad1.R;
import com.example.aplicacionactividad1.model.AppDatabase;
import com.example.aplicacionactividad1.model.Task;

public class AddEditTaskActivity extends AppCompatActivity {

    private EditText etTaskTitle, etTaskDescription, etCreatedAt;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_task);

        etTaskTitle = findViewById(R.id.etTaskTitle);
        etTaskDescription = findViewById(R.id.etTaskDescription);
        etCreatedAt = findViewById(R.id.etCreatedAt);
        btnSave = findViewById(R.id.btnSaveTask);

        btnSave.setOnClickListener(v -> {
            String title = etTaskTitle.getText().toString().trim();
            String description = etTaskDescription.getText().toString().trim();
            String date = etCreatedAt.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(this, "Task title cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            if (date.isEmpty()) {
                Toast.makeText(this, "Created_at cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            Task task = new Task();
            task.setTaskTitle(title);
            task.setTaskDescription(description);
            task.setCreatedAt(date);
            task.setCompleted(false);

            AppDatabase.getInstance(this).taskDao().insert(task);

            Toast.makeText(this, "Task saved successfully", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
