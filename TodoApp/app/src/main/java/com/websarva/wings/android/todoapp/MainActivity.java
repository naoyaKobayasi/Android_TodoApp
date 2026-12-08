package com.websarva.wings.android.todoapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private final ArrayList<String> tasks = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText editTask = findViewById(R.id.editTask);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        ListView listView = findViewById(R.id.listView);

        adapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,tasks);
        listView.setAdapter(adapter);

        buttonAdd.setOnClickListener(v -> {
            String task = editTask.getText().toString();
            if (task.isEmpty()) {
                Toast.makeText(this,"タスクを入力してください",Toast.LENGTH_SHORT).show();
                return;
            }
            tasks.add(task);
            adapter.notifyDataSetChanged();
            editTask.setText("");
        });

        listView.setOnItemLongClickListener((parent,view,position,id) -> {
            String task = tasks.get(position);
            tasks.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this,task + "を削除しました",Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}