package com.example.thisisexample.userdata;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.AutoCompleteTextView;
import android.widget.ArrayAdapter;

import okhttp3.*;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;
import com.example.thisisexample.usersesion.SessionManager;

public class Address_information extends AppCompatActivity {
    private AutoCompleteTextView etcolony;
    private EditText etpostcode, etstreet;
    private Button btnsave;
    private OkHttpClient client = new OkHttpClient();
    private List<ColonyOption> suggestionsList = new ArrayList<>();

    // Clase interna para mapear el JSON
    class ColonyOption {
        String colonia;
        String cp;

        @Override
        public String toString() {
            return colonia;
        }
    }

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

        loadAddressData();

        //cuando el usuario escribe en Colonia
        etcolony.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() >= 2) {
                    fetchSuggestions(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        //cuando el usuario selecciona una opción
        etcolony.setOnItemClickListener((parent, view, position, id) -> {
            ColonyOption selected = (ColonyOption) parent.getItemAtPosition(position);
            if (selected != null) {
                etcolony.setText(selected.colonia);
                etpostcode.setText(selected.cp);
            }
        });

        btnsave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAddressData();
            }
        });
    }

    private void fetchSuggestions(String query) {
        String url = "http://192.168.1.7/mi_api/codepost.php?search=" + query;

        Request request = new Request.Builder().url(url).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful() && response.body() != null) {
                    String json = response.body().string();
                    try {
                        List<ColonyOption> newList = new Gson().fromJson(json,
                                new TypeToken<List<ColonyOption>>() {
                                }.getType());

                        runOnUiThread(() -> {
                            if (!isFinishing() && newList != null) {
                                suggestionsList.clear();
                                suggestionsList.addAll(newList);
                                ArrayAdapter<ColonyOption> adapter = new ArrayAdapter<>(
                                        Address_information.this,
                                        android.R.layout.simple_dropdown_item_1line,
                                        suggestionsList);
                                etcolony.setAdapter(adapter);
                                adapter.notifyDataSetChanged();
                                if (!suggestionsList.isEmpty()) {
                                    etcolony.showDropDown();
                                }
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    private void initViews() {
        etcolony = findViewById(R.id.etcolony);
        etpostcode = findViewById(R.id.etpostcode);
        etstreet = findViewById(R.id.etstreet);
        btnsave = findViewById(R.id.btnsave);
    }

    private void saveAddressData() {
        SessionManager sessionManager = new SessionManager(this);
        String currentUserEmail = sessionManager.getCurrentUserEmail();

        if (currentUserEmail == null) {
            Toast.makeText(this, "Error: No se ha iniciado sesión", Toast.LENGTH_LONG).show();
            return;
        }

        String colony = etcolony.getText().toString().trim();
        String postcode = etpostcode.getText().toString().trim();
        String street = etstreet.getText().toString().trim();

        if (colony.isEmpty() || postcode.isEmpty() || street.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String userPrefsName = PREFS_NAME + "_" + currentUserEmail;
        SharedPreferences sharedPreferences = getSharedPreferences(userPrefsName, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putString(KEY_COLONY, colony);
        editor.putString(KEY_POSTCODE, postcode);
        editor.putString(KEY_STREET, street);
        editor.apply();

        Toast.makeText(this, "Dirección guardada correctamente", Toast.LENGTH_LONG).show();
        finish();
    }

    private void loadAddressData() {
        SessionManager sessionManager = new SessionManager(this);
        String currentUserEmail = sessionManager.getCurrentUserEmail();

        if (currentUserEmail == null) {
            etcolony.setText("");
            etpostcode.setText("");
            etstreet.setText("");
            return;
        }

        String userPrefsName = PREFS_NAME + "_" + currentUserEmail;
        SharedPreferences sharedPreferences = getSharedPreferences(userPrefsName, Context.MODE_PRIVATE);

        etcolony.setText(sharedPreferences.getString(KEY_COLONY, ""));
        etpostcode.setText(sharedPreferences.getString(KEY_POSTCODE, ""));
        etstreet.setText(sharedPreferences.getString(KEY_STREET, ""));
    }
}