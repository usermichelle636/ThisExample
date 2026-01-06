package com.example.thisisexample.menu;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thisisexample.R;

public class Transparencia extends AppCompatActivity {

    private TextView txtTituloInfo;
    private TextView txtInfoDesplegada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transparencia);

        txtTituloInfo = findViewById(R.id.txt_titulo_info);
        txtInfoDesplegada = findViewById(R.id.txt_info_desplegada);

        configurarBotones();
    }

    private void configurarBotones() {
        LinearLayout btnPortal = findViewById(R.id.btn_portal_transparencia);
        LinearLayout btnArmonizacion = findViewById(R.id.btn_armonizacion_contable);
        LinearLayout btnNormatividad = findViewById(R.id.btn_normatividad);
        LinearLayout btnArticulo70 = findViewById(R.id.btn_articulo_70);
        LinearLayout btnCuentaPublica = findViewById(R.id.btn_cuenta_publica);
        LinearLayout btnPlaneacion = findViewById(R.id.btn_planeacion_evaluacion);

        btnPortal.setOnClickListener(v -> mostrarInformacion("Portal de Transparencia",
                "Accede a la información pública de oficio del Ayuntamiento de Culiacán de acuerdo a la ley de transparencia. Aquí encontrarás:\n\n- Directorio de servidores públicos\n- Remuneraciones\n- Gastos de representación\n- Contratos y convenios\n- Trámites y servicios"));

        btnArmonizacion.setOnClickListener(v -> mostrarInformacion("Armonización Contable",
                "Información financiera gubernamental armonizada para garantizar la transparencia y rendición de cuentas. Incluye:\n\n- Estados financieros\n- Presupuesto de egresos\n- Ley de ingresos\n- Informes trimestrales"));

        btnNormatividad.setOnClickListener(v -> mostrarInformacion("Normatividad",
                "Consulta el marco jurídico que rige el actuar del Ayuntamiento:\n\n- Reglamentos municipales\n- Bandos de policía y gobierno\n- Leyes estatales y federales aplicables\n- Manuales de organización"));

        btnArticulo70.setOnClickListener(v -> mostrarInformacion("Artículo 70",
                "Obligaciones de transparencia comunes marcadas por la Ley General de Transparencia y Acceso a la Información Pública. Contiene 48 fracciones con información detallada sobre el funcionamiento del municipio."));

        btnCuentaPublica.setOnClickListener(v -> mostrarInformacion("Cuenta Pública",
                "Documento que informa sobre el ejercicio de los recursos públicos anuales. Permite evaluar los resultados de la gestión financiera y el cumplimiento de los objetivos de los programas gubernamentales."));

        btnPlaneacion.setOnClickListener(v -> mostrarInformacion("Planeación y Evaluación",
                "Instrumentos de planeación estratégica del desarrollo municipal:\n\n- Plan Municipal de Desarrollo\n- Programas operativos anuales\n- Indicadores de desempeño\n- Evaluaciones de resultados"));
    }

    private void mostrarInformacion(String titulo, String contenido) {
        if (txtTituloInfo.getVisibility() == View.GONE) {
            txtTituloInfo.setVisibility(View.VISIBLE);
            txtInfoDesplegada.setVisibility(View.VISIBLE);
        }

        txtTituloInfo.setText(titulo);
        txtInfoDesplegada.setText(contenido);
    }
}