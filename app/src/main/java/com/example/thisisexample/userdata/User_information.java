package com.example.thisisexample.userdata;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;
import com.example.thisisexample.usersesion.SessionManager;

public class User_information extends AppCompatActivity {
    private EditText etname, etphone;
    private Button btnsave;

    // Constantes para las claves de SharedPreferences
    public static final String PREFS_NAME = "UserPrefs";
    public static final String KEY_NAME = "name";
    public static final String KEY_PHONE = "phone";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_information);
        initViews();

        btnsave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAddressData();
            }
        });

        loadAddressData();

    }

    //vincular los elementos
    private void initViews() {
        etname = findViewById(R.id.etname);
        etphone = findViewById(R.id.etphone);
        btnsave = findViewById(R.id.btnsave);
    }

    //guardar los datos
    private void saveAddressData() {
        // Obtener el email del usuario actual
        SessionManager sessionManager = new SessionManager(this);
        String currentUserEmail = sessionManager.getCurrentUserEmail();

        if (currentUserEmail == null) {
            Toast.makeText(this, "Error: No se ha iniciado sesión", Toast.LENGTH_LONG).show();
            return;
        }

        String name = etname.getText().toString().trim();
        String phone = etphone.getText().toString().trim();

        // Validación para no guardar campos vacíos
        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        //Construir el nombre del archivo dinámicamente para cada usuario
        String userPrefsName = PREFS_NAME + "_" + currentUserEmail;
        SharedPreferences sharedPreferences = getSharedPreferences(userPrefsName, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Guardar los datos usando el formato clave-valor
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_PHONE, phone);

        // Aplicar los cambios.
        editor.apply();

        Toast.makeText(this, "Datos guardados correctamente", Toast.LENGTH_LONG).show();
        finish();
    }

    // cargar datos guardados
    private void loadAddressData() {
        // Obtener el email del usuario actual
        SessionManager sessionManager = new SessionManager(this);
        String currentUserEmail = sessionManager.getCurrentUserEmail();

        if (currentUserEmail == null) {
            return;
        }
        //Leer del archivo dinámico
        String userPrefsName = PREFS_NAME + "_" + currentUserEmail;
        SharedPreferences sharedPreferences = getSharedPreferences(userPrefsName, Context.MODE_PRIVATE);

        // Leer los datos guardados.
        String savedName = sharedPreferences.getString(KEY_NAME, "");
        String savedPhone = sharedPreferences.getString(KEY_PHONE, "");

        // Rellenar los EditText con los datos guardados
        etname.setText(savedName);
        etphone.setText(savedPhone);
    }
}
