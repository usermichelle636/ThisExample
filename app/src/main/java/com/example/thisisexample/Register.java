package com.example.thisisexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class Register extends AppCompatActivity {
    private EditText etName, etLastName, etPhone, etEmail2, etPassword2;
    private Button btnRegister;

    private final String SUPABASE_URL = "https://qfvgoljvvmwjjzeakjdw.supabase.co/rest/v1/users";
    private final String SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFmdmdvbGp2dm13amp6ZWFramR3Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjQxMjQ4NDgsImV4cCI6MjA3OTcwMDg0OH0.5TqlU2iy3xksrWxpnEzrq_zLSn0z5F_IKx8kw1PjPVM";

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
        btnRegister = findViewById(R.id.btnRegister);
    }

    public void OnRegister(View view) {
        String name = etName.getText().toString().trim();
        String lastname = etLastName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail2.getText().toString().trim();
        String password = etPassword2.getText().toString().trim();
        /*String type = "register";
        BackgroundWorker backgroundWorker = new BackgroundWorker(this);
        backgroundWorker.execute(type, name, lastname, phone, email, password);*/
        if (name.isEmpty() || lastname.isEmpty() || phone.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        OkHttpClient client = new OkHttpClient();
        MediaType JSON = MediaType.get("application/json; charset=utf-8");

        String json = "{"
                + "\"Name\": \"" + name + "\","
                + "\"LastName\": \"" + lastname + "\","
                + "\"Phone\": \"" + phone + "\","
                + "\"Email\": \"" + email + "\","
                + "\"Password\": \"" + password + "\""
                + "}";

        RequestBody body = RequestBody.create(json, JSON);

        Request request = new Request.Builder()
                .url(SUPABASE_URL)
                .addHeader("apikey", SUPABASE_KEY)
                .addHeader("Authorization", "Bearer " + SUPABASE_KEY)
                .addHeader("Content-Type", "application/json")
                .post(body)
                .build();
        client.newCall(request).enqueue(new Callback() {

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() ->
                        Toast.makeText(Register.this, "Error de conexión", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                runOnUiThread(() -> {
                    if (!response.isSuccessful()) {
                        Toast.makeText(Register.this, "Error al registrar", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Toast.makeText(Register.this, "Usuario Registrado", Toast.LENGTH_SHORT).show();

                    // Volver al login
                    Intent intent = new Intent(Register.this, Login.class);
                    startActivity(intent);
                    finish();
                });
            }
        });
    }
}