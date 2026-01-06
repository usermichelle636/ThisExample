package com.example.thisisexample.menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;
import com.example.thisisexample.report.LocationUser;

public class Denuncia extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_denuncia);
    }

    public void Next(View view) {
        Intent intent = new Intent(this, LocationUser.class);
        startActivity(intent);
    }
}