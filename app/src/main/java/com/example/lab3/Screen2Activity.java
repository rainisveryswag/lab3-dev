package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Screen2Activity extends AppCompatActivity {

    private TextView recap;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen2);

        recap   = findViewById(R.id.recap);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();

        String alias  = intent.getStringExtra("alias");
        String signal = intent.getStringExtra("signal");
        String line   = intent.getStringExtra("line");
        String drop   = intent.getStringExtra("drop");
        String zone   = intent.getStringExtra("zone");

        recap.setText(
                "> ALIAS    " + safe(alias)  + "\n" +
                "> SIGNAL   " + safe(signal) + "\n" +
                "> LINE     " + safe(line)   + "\n" +
                "> DROP     " + safe(drop)   + "\n" +
                "> ZONE     " + safe(zone)
        );

        btnBack.setOnClickListener(v -> finish());
    }

    private String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "—" : s.trim();
    }
}
