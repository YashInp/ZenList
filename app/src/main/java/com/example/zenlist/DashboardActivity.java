package com.example.zenlist;
import com.example.zenlist.R;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.app.AlertDialog;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private TextView textViewName, textViewSubtitle;
    private Button buttonAddTask, buttonClearTasks;
    private TaskDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        textViewName = findViewById(R.id.textViewName);
        textViewSubtitle = findViewById(R.id.textViewSubtitle);
        buttonAddTask = findViewById(R.id.buttonAddTask);
        buttonClearTasks = findViewById(R.id.buttonClearTasks);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        dbHelper = new TaskDatabaseHelper(this);

        String userName = getIntent().getStringExtra("userName");
        textViewName.setText("Welcome, " + userName + "!");

        // Load tasks when activity starts
        showTasks();

        buttonAddTask.setOnClickListener(v -> showAddTaskDialog());

        buttonClearTasks.setOnClickListener(v -> {
            dbHelper.clearTasks();
            showTasks();
        });
    }

    private void showAddTaskDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Task");

        final EditText input = new EditText(this);
        builder.setView(input);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String taskName = input.getText().toString();

            // Save to database
            dbHelper.addTask(taskName);

            // Refresh subtitle with all tasks
            showTasks();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    // Show all tasks from database
    private void showTasks() {
        ArrayList<String> tasks = dbHelper.getAllTasks();
        if (tasks.isEmpty()) {
            textViewSubtitle.setText("No tasks yet.");
        } else {
            StringBuilder allTasks = new StringBuilder("Tasks:\n");
            for (int i = 0; i < tasks.size(); i++) {
                allTasks.append(i + 1).append(". ").append(tasks.get(i)).append("\n");
            }
            textViewSubtitle.setText(allTasks.toString());
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_dashboard, menu);
        return true;

    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        int id = item.getItemId();

        if (id == R.id.action_account) {
            textViewName.setText("Account clicked");
            return true;
        } else if (id == R.id.action_progress) {
            textViewName.setText("Progress clicked");
            return true;
        } else if (id == R.id.action_logout) {
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}

