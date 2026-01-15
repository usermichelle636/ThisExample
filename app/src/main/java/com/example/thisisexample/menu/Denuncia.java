package com.example.thisisexample.menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;
import com.example.thisisexample.report.LocationUser;

public class Denuncia extends AppCompatActivity {
    private Spinner denunciaSpinner;
    private EditText etMultiLine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_denuncia);
        denunciaSpinner = findViewById(R.id.denuncia_sp);
        etMultiLine = findViewById(R.id.etMultiLine);
    }

    public void Next(View view) {
        String tipoDenuncia = denunciaSpinner.getSelectedItem().toString();
        String descripcionDenuncia = etMultiLine.getText().toString();

        Intent intent = new Intent(this, LocationUser.class);
        intent.putExtra("tipo_denuncia", tipoDenuncia);
        intent.putExtra("descripcion_denuncia", descripcionDenuncia);
        startActivity(intent);
    }
}
