package com.example.thisisexample.menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;
import com.example.thisisexample.report.LocationUser;

public class Denuncia extends AppCompatActivity {
    private Spinner denunciaSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_denuncia);
        denunciaSpinner = findViewById(R.id.denuncia_spinner);
    }

    public void Next(View view) {
        String tipoDenuncia = denunciaSpinner.getSelectedItem().toString();

        Intent intent = new Intent(this, LocationUser.class);
        intent.putExtra("tipo_denuncia", tipoDenuncia);
        startActivity(intent);
    }
}
