package com.example.thisisexample.report;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.thisisexample.R;
import com.example.thisisexample.userdata.Address_information;
import com.example.thisisexample.usersesion.SessionManager;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.Priority;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

public class LocationUser extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private FusedLocationProviderClient mFusedLocationClient;
    private LocationCallback locationCallback;

    private final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private final int GPS_REQUEST_CODE = 2;
    private Button btnnext;
    private EditText etcolony, etpostcode, etstreet;
    private LatLng userLocation;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location_user);
        initViews();
        loadAddressData();

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        enableMyLocation();
    }

    private void enableMyLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            // Si tenemos el permiso, ahora verificamos el GPS.
            checkGpsStatus();
        } else {
            // Si no tenemos permiso, lo solicitamos.
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        }
    }

    // verficar y pedir encender gps
    private void checkGpsStatus() {
        LocationRequest locationRequest = new LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000).build();
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder().addLocationRequest(locationRequest);

        SettingsClient client = LocationServices.getSettingsClient(this);
        Task<LocationSettingsResponse> task = client.checkLocationSettings(builder.build());

        task.addOnSuccessListener(this, new OnSuccessListener<LocationSettingsResponse>() {
            @Override
            public void onSuccess(LocationSettingsResponse locationSettingsResponse) {
                //obtener la ubicación.
                requestCurrentLocation();
            }
        });

        task.addOnFailureListener(this, new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                if (e instanceof ResolvableApiException) {
                    try {
                        //pedir al usuario que active el GPS.
                        ResolvableApiException resolvable = (ResolvableApiException) e;
                        resolvable.startResolutionForResult(LocationUser.this, GPS_REQUEST_CODE);
                    } catch (IntentSender.SendIntentException sendEx) {
                    }
                }
            }
        });
    }

    private void requestCurrentLocation() {
        // Comprobación de seguridad para el permiso
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        mMap.setMyLocationEnabled(true);

        LocationRequest locationRequest = new LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000)
                .setWaitForAccurateLocation(false)
                .setMinUpdateIntervalMillis(2000)
                .setMaxUpdateDelayMillis(10000)
                .build();

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                Location lastLocation = locationResult.getLastLocation();
                if (lastLocation != null) {
                    userLocation = new LatLng(lastLocation.getLatitude(), lastLocation.getLongitude()); // Guardamos aquí
                    mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(userLocation, 15f));
                    stopLocationUpdates();
                }
            }
        };
        mFusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper());
    }

    private void stopLocationUpdates() {
        if (locationCallback != null) {
            mFusedLocationClient.removeLocationUpdates(locationCallback);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permiso de ubicación concedido
                enableMyLocation();
            } else {
                Toast.makeText(this, "Permiso de ubicación denegado.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == GPS_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                // El usuario activó el GPS. obtenemos la ubicación.
                requestCurrentLocation();
            } else {
                // El usuario no activó el GPS.
                Toast.makeText(this, "El GPS es necesario para mostrar la ubicación.", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopLocationUpdates();
    }

    private void initViews() {
        btnnext = findViewById(R.id.btnnext);
        etcolony = findViewById(R.id.etcolony);
        etpostcode = findViewById(R.id.etpostcode);
        etstreet = findViewById(R.id.etstreet);
    }

    public void Next(View view) {
        String tipoDenuncia = getIntent().getStringExtra("tipo_denuncia");
        String colonia = etcolony.getText().toString();
        String cp = etpostcode.getText().toString();
        String calle = etstreet.getText().toString();

        double lat = 0;
        double lon = 0;

        if (userLocation != null) {
            lat = userLocation.latitude;
            lon = userLocation.longitude;
        }

        Intent intent = new Intent(this, Photo.class);
        intent.putExtra("tipo_denuncia", tipoDenuncia);
        intent.putExtra("colonia", colonia);
        intent.putExtra("cp", cp);
        intent.putExtra("calle", calle);
        intent.putExtra("lat", lat);
        intent.putExtra("lon", lon);
        startActivity(intent);
    }

    private void loadAddressData() {
        //SessionManager para saber quién es el usuario actual
        SessionManager sessionManager = new SessionManager(this);
        String currentUserEmail = sessionManager.getCurrentUserEmail();

        if (currentUserEmail == null) {
            etcolony.setText("");
            etpostcode.setText("");
            etstreet.setText("");
            return;
        }

        String userPrefsName = Address_information.PREFS_NAME + "_" + currentUserEmail;
        SharedPreferences sharedPreferences = getSharedPreferences(userPrefsName, Context.MODE_PRIVATE);

        // Leemos los datos guardados. Si no existen, el valor por defecto será un string vacío
        String savedColony = sharedPreferences.getString(Address_information.KEY_COLONY, "");
        String savedPostcode = sharedPreferences.getString(Address_information.KEY_POSTCODE, "");
        String savedStreet = sharedPreferences.getString(Address_information.KEY_STREET, "");

        // Rellenamos los EditText
        etcolony.setText(savedColony);
        etpostcode.setText(savedPostcode);
        etstreet.setText(savedStreet);
    }
}
