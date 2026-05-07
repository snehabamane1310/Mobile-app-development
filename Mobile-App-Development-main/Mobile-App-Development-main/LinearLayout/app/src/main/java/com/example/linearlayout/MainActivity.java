package com.example.linearlayout;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail;
    Button btnYes,btnNo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Linking XML views with Java
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        btnYes = findViewById(R.id.btnYes);
        btnNo = findViewById(R.id.btnNo);
        boolean sub = true;

        // Button Click Event
        btnYes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = etName.getText().toString();
                String email = etEmail.getText().toString();

                Toast.makeText(MainActivity.this,
                        "Student name is name " + name + "\nEmail: " + email,
                        Toast.LENGTH_LONG).show();
            }
        });

        btnNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String email = etEmail.getText().toString();

                Toast.makeText(MainActivity.this,
                        "Teacher name is " + name + "\nEmail: " + email,
                        Toast.LENGTH_LONG).show();
            }

        });
    }
}
