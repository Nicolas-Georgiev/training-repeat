package com.example.traningrepeat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetalleEntrenamientoActivity extends AppCompatActivity {

    private ImageView ivTipoIcon;
    private TextView tvNombreDetalle;
    private TextView tvTipoDetalle;
    private TextView tvDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_entrenamiento);

        initializeViews();
        setupData();
    }

    private void initializeViews() {
        ivTipoIcon = findViewById(R.id.ivTipoIconDetalle);
        tvNombreDetalle = findViewById(R.id.tvNombreDetalle);
        tvTipoDetalle = findViewById(R.id.tvTipoDetalle);
        tvDescripcion = findViewById(R.id.tvDescripcion);
    }

    private void setupData() {
        Intent intent = getIntent();
        if (intent != null) {
            String nombre = intent.getStringExtra("nombre");
            String tipo = intent.getStringExtra("tipo");
            int posicion = intent.getIntExtra("posicion", 0);

            if (nombre != null) {
                tvNombreDetalle.setText(nombre);
            }
            if (tipo != null) {
                String tipoTexto = getString(R.string.tipo_label) + " " + tipo;
                tvTipoDetalle.setText(tipoTexto);
            }

            setIconForPosition(posicion);
            setDescripcionForPosition(posicion);
        }
    }

    private void setIconForPosition(int posicion) {
        int iconResource;

        switch (posicion) {
            case 0:
                iconResource = R.drawable.correr;
                break;
            case 1:
                iconResource = R.drawable.lift;
                break;
            case 2:
                iconResource = R.drawable.yoga;
                break;
            case 3:
                iconResource = R.drawable.fut;
                break;
            default:
                iconResource = R.drawable.correr;
                break;
        }

        ivTipoIcon.setImageResource(iconResource);
    }

    private void setDescripcionForPosition(int posicion) {
        String descripcion;

        switch (posicion) {
            case 0:
                descripcion = getString(R.string.descripcion_cardio);
                break;
            case 1:
                descripcion = getString(R.string.descripcion_fuerza);
                break;
            case 2:
                descripcion = getString(R.string.descripcion_yoga);
                break;
            case 3:
                descripcion = getString(R.string.descripcion_funcional);
                break;
            default:
                descripcion = getString(R.string.descripcion_default);
                break;
        }

        tvDescripcion.setText(descripcion);
    }
}
