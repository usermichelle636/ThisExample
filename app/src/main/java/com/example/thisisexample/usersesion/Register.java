package com.example.thisisexample.usersesion;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;

public class Register extends AppCompatActivity {
    private EditText etName, etLastName, etPhone, etEmail2, etPassword2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etLastName = findViewById(R.id.etLastName);
        etPhone = findViewById(R.id.etPhone);
        etEmail2 = findViewById(R.id.etEmail2);
        etPassword2 = findViewById(R.id.etPassword2);
    }

    public void OnRegister(View view) {
        String name = etName.getText().toString().trim();
        String lastname = etLastName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail2.getText().toString().trim();
        String password = etPassword2.getText().toString().trim();
        String type = "register";

        if (name.isEmpty() || lastname.isEmpty() || phone.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        if (phone.length() != 10) {
            Toast.makeText(this, "El número de teléfono debe tener 10 dígitos", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail2.setError("El formato del email no es válido");
            etEmail2.requestFocus();
            Toast.makeText(this, "Por favor, ingresa un email válido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!email.toLowerCase().endsWith("@gmail.com")) {
            etEmail2.setError("Solo se aceptan correos de @gmail.com");
            etEmail2.requestFocus();
            Toast.makeText(this, "Por el momento solo se aceptan correos de Gmail", Toast.LENGTH_SHORT).show();
            return;
        }

        BackgroundWorker backgroundWorker = new BackgroundWorker(this);
        backgroundWorker.execute(type, name, lastname, phone, email, password);
    }
}