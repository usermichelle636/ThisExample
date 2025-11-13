package com.example.thisisexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    private EditText etName, etLastName, etPhone, etEmail, etPassword;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Inicializar vistas
        initViews();

        // Configurar el botón de registro
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
    }

    private void initViews() {
        // Inicializar EditTexts
        etName = findViewById(R.id.etname);
        etLastName = findViewById(R.id.etlastname);
        etPhone = findViewById(R.id.etphone);
        etEmail = findViewById(R.id.etemail);
        etPassword = findViewById(R.id.etpassword);

        // Inicializar botón
        btnRegister = findViewById(R.id.bitmegistrer);    }

    private void registerUser() {
        // Obtener datos de los campos
        String name = etName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validar campos vacíos
        if (name.isEmpty() || lastName.isEmpty() || phone.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar formato de email
        if (!isValidEmail(email)) {
            Toast.makeText(this, "Por favor ingresa un email válido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar longitud de contraseña
        if (password.length() < 6) {
            Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar formato de teléfono (opcional)
        if (!isValidPhone(phone)) {
            Toast.makeText(this, "Por favor ingresa un número de teléfono válido", Toast.LENGTH_SHORT).show();
            return;
        }

        // Aquí iría la lógica para guardar en base de datos o enviar a servidor
        boolean registrationSuccess = saveUserData(name, lastName, phone, email, password);

        if (registrationSuccess) {
            // Registro exitoso
            Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show();

            // Redirigir a la actividad principal o de login
            Intent intent = new Intent(Register.this, MainActivity.class);
            startActivity(intent);
            finish(); // Cerrar esta actividad
        } else {
            Toast.makeText(this, "Error en el registro. Intenta nuevamente.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean isValidEmail(String email) {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}";
        return email.matches(emailPattern);
    }

    private boolean isValidPhone(String phone) {
        // Validar que el teléfono contenga solo números y tenga al menos 10 dígitos
        return phone.matches("\\d{10,}");
    }

    private boolean saveUserData(String name, String lastName, String phone, String email, String password) {
        // Aquí implementas la lógica para guardar los datos
        // Por ejemplo:

        // 1. Guardar en SharedPreferences (para datos simples)
        /*
        SharedPreferences sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", name);
        editor.putString("email", email);
        editor.apply();
        */

        // 2. Guardar en base de datos SQLite
        /*
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        return dbHelper.addUser(name, lastName, phone, email, password);
        */

        // 3. Enviar a un servidor web (API REST)
        /*
        return ApiClient.registerUser(name, lastName, phone, email, password);
        */

        // Por ahora, simulamos un registro exitoso
        return true;
    }

    // Método para limpiar los campos después del registro
    private void clearFields() {
        etName.setText("");
        etLastName.setText("");
        etPhone.setText("");
        etEmail.setText("");
        etPassword.setText("");
    }

    // Opcional: Método para manejar el botón de retroceso
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, Login.class);
        startActivity(intent);
        finish();
    }
}