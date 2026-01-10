package com.example.thisisexample.menu;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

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
        findViewById(R.id.button_predial).setOnClickListener(v -> openUrl("https://pagos.culiacan.gob.mx/predial/"));
        findViewById(R.id.button_whatsapp).setOnClickListener(v -> openUrl("https://api.whatsapp.com/send?phone=526677580101"));
        findViewById(R.id.button_tramites).setOnClickListener(v -> openUrl("http://tramites.culiacan.gob.mx/consultatramites/site.aspx"));
        findViewById(R.id.button_multas_transito).setOnClickListener(v -> openUrl("https://pagos.culiacan.gob.mx/multas-transito"));
        findViewById(R.id.button_multas_municipales).setOnClickListener(v -> openUrl("https://pagos.culiacan.gob.mx/multas-municipales"));
        findViewById(R.id.button_multas_federales).setOnClickListener(v -> openUrl("https://pagos.culiacan.gob.mx/multas-federales"));
        findViewById(R.id.button_recibos).setOnClickListener(v -> openUrl("https://validarecibo.culiacan.gob.mx/#/home"));
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}
