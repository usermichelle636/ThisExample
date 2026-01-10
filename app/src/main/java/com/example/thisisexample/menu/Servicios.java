package com.example.thisisexample.menu;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;

public class Servicios extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);
        setupServiceLinks();
    }

    private void setupServiceLinks() {
        // Trámites y Requisitos
        findViewById(R.id.service_predial_tv).setOnClickListener(v -> openUrl("https://www.culiacan.gob.mx/predial/"));
        findViewById(R.id.service_japac_tv).setOnClickListener(v -> openUrl("https://www.japac.gob.mx/recibo/"));
        findViewById(R.id.service_licencias_tv).setOnClickListener(v -> openUrl("https://www.culiacan.gob.mx/servicios/licencias-de-construccion/"));
        findViewById(R.id.service_empresas_tv).setOnClickListener(v -> openUrl("https://www.culiacan.gob.mx/servicios/sare/"));

        // Pagos en Línea
        findViewById(R.id.service_pago_predial_tv).setOnClickListener(v -> openUrl("https://pagos.culiacan.gob.mx/predial/"));
        findViewById(R.id.service_pago_multas_tv).setOnClickListener(v -> openUrl("https://pagos.culiacan.gob.mx/multas/"));

        // Consultas
        findViewById(R.id.service_consulta_adeudo_tv).setOnClickListener(v -> openUrl("https://servicios.sinaloa.gob.mx/vehicular-adeudo"));
        findViewById(R.id.service_directorio_tv).setOnClickListener(v -> openUrl("https://www.culiacan.gob.mx/directorio/"));
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}
