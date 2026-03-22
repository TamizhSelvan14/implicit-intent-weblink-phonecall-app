package com.example.implicitintentweblinkandphonecallapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etUrl = findViewById(R.id.etUrl);
        EditText etPhone = findViewById(R.id.etPhone);
        Button btnLaunch = findViewById(R.id.btnLaunch);
        Button btnRing = findViewById(R.id.btnRing);
        Button btnCloseApp = findViewById(R.id.btnCloseApp);

        btnLaunch.setOnClickListener(v -> {
            String url = etUrl.getText().toString().trim();

            if (url.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter a URL", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }

            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(browserIntent);
        });

        btnRing.setOnClickListener(v -> {
            String phoneText = etPhone.getText().toString().trim();
            if (phoneText.isEmpty()) {
                Toast.makeText(this, "Enter a phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            String cleaned = phoneText.replaceAll("[^0-9+]", "");
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + cleaned));
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "No dialer app available", Toast.LENGTH_SHORT).show();
            }
        });

        btnCloseApp.setOnClickListener(v -> finishAffinity());
    }
}
