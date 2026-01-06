package com.example.thisisexample.userdata;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;

public class User extends AppCompatActivity {
    Button buttonA, buttonB;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);
        buttonA = findViewById(R.id.buttonA);
        buttonB = findViewById(R.id.buttonB);

        buttonA.setOnClickListener(v -> {
            Intent intentA = new Intent(User.this, User_information.class);
            startActivity(intentA);
        });
        buttonB.setOnClickListener(v -> {
            Intent intentB = new Intent(User.this, Address_information.class);
            startActivity(intentB);
        });
    }
}