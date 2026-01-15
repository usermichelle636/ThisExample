package com.example.thisisexample.report;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.thisisexample.R;
import com.example.thisisexample.menu.MainActivity;
import com.example.thisisexample.usersesion.SessionManager;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class Photo extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_CODE = 100;
    private static final int CAMERA_REQUEST = 1;
    private static final int GALLERY_REQUEST = 2;
    private Bitmap photoBitmap;

    ImageView imgView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo);
        initViews();
    }

    public void onClick(View view) {
        checkCameraPermissionAndOpenCamera();
    }

    public void openGallery(View view) {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, GALLERY_REQUEST);
    }

    public void next(View view) {
        if (photoBitmap == null) {
            Toast.makeText(this, "Por favor, toma una foto primero", Toast.LENGTH_SHORT).show();
            return;
        }
        enviarReporteFinal();
    }

    private void enviarReporteFinal() {
        //Obtener el email de la sesión actual usando SessionManager
        SessionManager sessionManager = new SessionManager(this);
        String emailUsuario = sessionManager.getCurrentUserEmail();

        if (emailUsuario == null || emailUsuario.isEmpty()) {
            Toast.makeText(this, "Sesión no válida. Inicia sesión de nuevo.", Toast.LENGTH_SHORT).show();
            return;
        }

        //Recuperar datos acumulados de los Intents pasados por LocationUser
        String tipo = getIntent().getStringExtra("tipo_denuncia");
        String descripcion = getIntent().getStringExtra("descripcion_denuncia");
        String col = getIntent().getStringExtra("colonia");
        String cp = getIntent().getStringExtra("cp");
        String calle = getIntent().getStringExtra("calle");
        double lat = getIntent().getDoubleExtra("lat", 0);
        double lon = getIntent().getDoubleExtra("lon", 0);

        //Convertir Bitmap a Base64
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        //Reducimos la calidad al 70% para no saturar la red/DB con el LONGBLOB
        photoBitmap.compress(Bitmap.CompressFormat.JPEG, 70, baos);
        String imagenBase64 = Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);

        OkHttpClient client = new OkHttpClient();

        RequestBody formBody = new FormBody.Builder()
                .add("email", emailUsuario)
                .add("value", tipo != null ? tipo : "No especificado")
                .add("description", descripcion != null ? descripcion : "")
                .add("colony", col != null ? col : "")
                .add("codepost", cp != null ? cp : "")
                .add("street", calle != null ? calle : "")
                .add("latitude", String.valueOf(lat))
                .add("longitude", String.valueOf(lon))
                .add("image", imagenBase64)
                .build();

        Request request = new Request.Builder()
                .url("http://192.168.1.6/mi_api/report.php")
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull java.io.IOException e) {
                runOnUiThread(() -> Toast.makeText(Photo.this, "Error de conexión: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws java.io.IOException {
                final String responseData = response.body() != null ? response.body().string() : "";
                runOnUiThread(() -> {
                    if (response.isSuccessful() && responseData.toLowerCase().contains("enviado")) {
                        Toast.makeText(Photo.this, "Reporte enviado", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(Photo.this, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(Photo.this, "Servidor: " + responseData, Toast.LENGTH_LONG).show();
                    }
                });
            }
        });
    }

    private void initViews() {
        imgView = findViewById(R.id.imageView);
    }

    private void checkCameraPermissionAndOpenCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_DENIED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
        } else {
            onCamera();
        }
    }

    private void onCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Validar que exista una app de cámara instalada
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, CAMERA_REQUEST);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                onCamera();
            } else {
                Toast.makeText(this, "Se requiere permiso de cámara para tomar la foto", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK && data != null) {
            photoBitmap = (Bitmap) data.getExtras().get("data");
            imgView.setImageBitmap(photoBitmap);
        } else if (requestCode == GALLERY_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri selectedImage = data.getData();
            try {
                photoBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImage);
                imgView.setImageBitmap(photoBitmap);
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Error al cargar la imagen", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
