package com.example.me221;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.me221.R;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        String name = getIntent().getStringExtra("name");
        String age = getIntent().getStringExtra("age");

        if (name == null) {
            name = "";
        }
        if (age == null) {
            age = "";
        }

        TextView tvHello = findViewById(R.id.tvHello);
        tvHello.setText(getString(R.string.hello_format, name, age));

        EditText etBack = findViewById(R.id.etBack);

        findViewById(R.id.btnReturn).setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra(
                    "result_text",
                    etBack.getText().toString().trim()
            );
            setResult(RESULT_OK, data);
            finish();
        });

        findViewById(R.id.btnClose).setOnClickListener(v -> {
            // Закрыть экран без возврата результата
            finish();
        });
    }
}