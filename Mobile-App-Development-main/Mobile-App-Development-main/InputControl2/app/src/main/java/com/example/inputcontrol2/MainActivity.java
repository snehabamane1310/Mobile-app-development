package com.example.inputcontrol2;

import androidx.appcompat.app.AppCompatActivity;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    Button button1, button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toast on app start
        Toast.makeText(getApplicationContext(),
                "Welcome to Android program",
                Toast.LENGTH_SHORT).show();

        progressBar = findViewById(R.id.progress);
        button1 = findViewById(R.id.button);
        button2 = findViewById(R.id.button1);

        // Show simple ProgressBar
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressBar.setVisibility(View.VISIBLE);
            }
        });

        // Show ProgressDialog
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ProgressDialog progressDialog =
                        new ProgressDialog(MainActivity.this);

                progressDialog.setCancelable(true);
                progressDialog.setMessage("File downloading...");
                progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
                progressDialog.setProgress(0);
                progressDialog.setMax(100);

                progressDialog.show();
            }
        });
    }
}