package com.example.aplicacionactividad1.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aplicacionactividad1.R;
import com.example.aplicacionactividad1.model.AppDatabase;
import com.example.aplicacionactividad1.model.Task;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerTasks;
    private Button btnAddTask;
    private TaskAdapter adapter;
    private List<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerTasks = findViewById(R.id.recyclerTasks);
        btnAddTask = findViewById(R.id.btnAddTask);

        // Cargar tareas
        taskList = AppDatabase.getInstance(this).taskDao().getAllTasks();

        adapter = new TaskAdapter(taskList);
        recyclerTasks.setLayoutManager(new LinearLayoutManager(this));
        recyclerTasks.setAdapter(adapter);

        // Botón para agregar tarea
        btnAddTask.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddEditTaskActivity.class);
            startActivity(intent);
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refrescar lista
        taskList.clear();
        taskList.addAll(AppDatabase.getInstance(this).taskDao().getAllTasks());
        adapter.notifyDataSetChanged();
    }
}
