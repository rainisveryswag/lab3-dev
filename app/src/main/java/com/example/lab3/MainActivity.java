package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText alias, signal, line, drop, zone;
    private Button btnLaunch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        alias     = findViewById(R.id.alias);
        signal    = findViewById(R.id.signal);
        line      = findViewById(R.id.line);
        drop      = findViewById(R.id.drop);
        zone      = findViewById(R.id.zone);
        btnLaunch = findViewById(R.id.btnLaunch);

        btnLaunch.setOnClickListener(v -> {

            String sAlias  = alias.getText().toString().trim();
            String sSignal = signal.getText().toString().trim();
            String sLine   = line.getText().toString().trim();
            String sDrop   = drop.getText().toString().trim();
            String sZone   = zone.getText().toString().trim();

            if (sAlias.isEmpty() || sSignal.isEmpty()) {
                Toast.makeText(this,
                        "ALIAS and SIGNAL are required.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(MainActivity.this, Screen2Activity.class);
            i.putExtra("alias",  sAlias);
            i.putExtra("signal", sSignal);
            i.putExtra("line",   sLine);
            i.putExtra("drop",   sDrop);
            i.putExtra("zone",   sZone);
            startActivity(i);
        });
    }
}
