package com.example.thisisexample;

import static com.example.thisisexample.MainActivity.SUPABASE_URL;
import static com.example.thisisexample.MainActivity.SUPABASE_KEY;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class Login extends AppCompatActivity {
    private EditText etEmail, etPassword;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
    }

    public void OnLogin(View view) {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String type = "login";

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        BackgroundWorker backgroundWorker = new BackgroundWorker(this);
        backgroundWorker.execute(type, email, password);
        /*OkHttpClient client = new OkHttpClient();

        // Primero, busca al usuario por su email
        String url = SUPABASE_URL + "?Email=eq." + email + "&select=Password";

        Request request = new Request.Builder()
                .url(url)
                .addHeader("apikey", SUPABASE_KEY)
                .addHeader("Authorization", "Bearer " + SUPABASE_KEY)
                .build();

        client.newCall(request).enqueue(new Callback() {

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() ->
                        Toast.makeText(Login.this, "Error de conexión", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                final String resp = response.body().string();

                runOnUiThread(() -> {
                    if (!response.isSuccessful() || resp.equals("[]")) {
                        Toast.makeText(Login.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Parsear la respuesta para obtener el hash de la contraseña
                    Gson gson = new Gson();
                    JsonArray jsonArray = gson.fromJson(resp, JsonArray.class);

                    if (!jsonArray.isEmpty()) {
                        JsonElement element = jsonArray.get(0);
                        JsonObject jsonObject = element.getAsJsonObject();
                        String hashedPasswordFromDB = jsonObject.get("Password").getAsString();

                        // Verificar la contraseña ingresada con el hash de la BD
                        if (BCrypt.checkpw(password, hashedPasswordFromDB)) {
                            Toast.makeText(Login.this, "Login Exitoso", Toast.LENGTH_SHORT).show();

                            // Aquí vas a tu siguiente actividad
                            Intent intent = new Intent(Login.this, MainActivity.class);
                            MainActivity.isLoggedIn = true;
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                        } else {
                            Toast.makeText(Login.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(Login.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });*/
    }
}