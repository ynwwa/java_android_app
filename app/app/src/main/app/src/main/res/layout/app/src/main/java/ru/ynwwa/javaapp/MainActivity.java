package ru.ynwwa.javaapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private final ArrayList<String> tasks = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etTask = findViewById(R.id.etTask);
        Button btnAdd = findViewById(R.id.btnAdd);
        ListView lvTasks = findViewById(R.id.lvTasks);
        tvCount = findViewById(R.id.tvCount);

        tasks.add("Создать проект на Java Android");
        tasks.add("Собрать APK через GitHub Actions");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tasks);
        lvTasks.setAdapter(adapter);
        updateCount();

        btnAdd.setOnClickListener(v -> {
            String text = etTask.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(this, "Введите текст задачи", Toast.LENGTH_SHORT).show();
                return;
            }
            tasks.add(0, text);
            adapter.notifyDataSetChanged();
            etTask.setText("");
            updateCount();
        });

        lvTasks.setOnItemClickListener((parent, view, position, id) -> {
            tasks.remove(position);
            adapter.notifyDataSetChanged();
            updateCount();
            Toast.makeText(this, "Задача удалена", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateCount() {
        tvCount.setText("Всего задач: " + tasks.size() + " (нажми на задачу, чтобы удалить)");
    }
}
