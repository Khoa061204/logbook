package com.example.todolist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.todolist.db.TaskDAO;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final int ADD_TASK_REQUEST = 1;
    private ArrayList<Task> taskList;
    private TaskAdapter adapter;
    private RecyclerView recyclerView;
    private TaskDAO taskDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize database
        taskDAO = new TaskDAO(this);
        taskDAO.open();

        taskList = new ArrayList<>();
        recyclerView = findViewById(R.id.taskList);
        adapter = new TaskAdapter(taskList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Load tasks from database
        loadTasks();

        FloatingActionButton fabAddTask = findViewById(R.id.fabAddTask);
        fabAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                startActivityForResult(intent, ADD_TASK_REQUEST);
            }
        });

        // Set up swipe to delete
        ItemTouchHelper.SimpleCallback swipeToDelete = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Task task = taskList.get(position);
                taskDAO.deleteTask(task.getId());
                taskList.remove(position);
                adapter.notifyItemRemoved(position);
            }
        };
        new ItemTouchHelper(swipeToDelete).attachToRecyclerView(recyclerView);
    }

    private void loadTasks() {
        taskList.clear();
        taskList.addAll(taskDAO.getAllTasks());
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ADD_TASK_REQUEST && resultCode == RESULT_OK && data != null) {
            Task newTask = (Task) data.getSerializableExtra("task");
            if (newTask != null) {
                long id = taskDAO.insertTask(newTask);
                newTask.setId(id);
                taskList.add(newTask);
                adapter.notifyItemInserted(taskList.size() - 1);
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        taskDAO.close();
    }
}