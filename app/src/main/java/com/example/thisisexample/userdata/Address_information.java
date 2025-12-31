package com.example.thisisexample.userdata;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View; // Importar View para el OnClickListenerimport android.widget.Button;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast; // Importar Toast para los mensajes

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;

public class Address_information extends AppCompatActivity {
    private EditText etcolony, etpostcode, etstreet;
    private Button btnsave;

    // Constantes para las claves de SharedPreferences
    public static final String PREFS_NAME = "AddressPrefs";
    public static final String KEY_COLONY = "colony";
    public static final String KEY_POSTCODE = "postcode";
    public static final String KEY_STREET = "street";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address_information);
        initViews();

        btnsave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAddressData();
            }
        });

        //Cargar los datos guardados al iniciar
        loadAddressData();

    }
    //vincular los elementos
    private void initViews() {
        etcolony = findViewById(R.id.etcolony);
        etpostcode = findViewById(R.id.etpostcode);
        etstreet = findViewById(R.id.etstreet);
        btnsave = findViewById(R.id.btnsave);
    }

    //guardar los datos
    private void saveAddressData() {
        String colony = etcolony.getText().toString().trim();
        String postcode = etpostcode.getText().toString().trim();
        String street = etstreet.getText().toString().trim();

        // Validación para no guardar campos vacíos
        if (colony.isEmpty() || postcode.isEmpty() || street.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Guardar los datos usando el formato clave-valor
        editor.putString(KEY_COLONY, colony);
        editor.putString(KEY_POSTCODE, postcode);
        editor.putString(KEY_STREET, street);

        // Aplicar los cambios.
        editor.apply();

        Toast.makeText(this, "Dirección guardada correctamente", Toast.LENGTH_LONG).show();
        finish();
    }

    // cargar datos guardados
    private void loadAddressData() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Leer los datos guardados.
        String savedColony = sharedPreferences.getString(KEY_COLONY, "");
        String savedPostcode = sharedPreferences.getString(KEY_POSTCODE, "");
        String savedStreet = sharedPreferences.getString(KEY_STREET, "");

        // Rellenar los EditText con los datos guardados
        etcolony.setText(savedColony);
        etpostcode.setText(savedPostcode);
        etstreet.setText(savedStreet);
    }
}
