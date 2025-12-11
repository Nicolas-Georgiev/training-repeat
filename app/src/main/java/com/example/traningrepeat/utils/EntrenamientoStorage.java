package com.example.traningrepeat.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.traningrepeat.entrenamientos.Entrenamiento;
import java.util.ArrayList;
import java.util.List;

public class EntrenamientoStorage {
    private static final String PREF_NAME = "entrenamientos_prefs";
    private static final String KEY_ENTRENAMIENTOS_NOMBRES = "entrenamientos_nombres";
    private static final String KEY_ENTRENAMIENTOS_TIPOS = "entrenamientos_tipos";
    private static final String SEPARATOR = "###";

    private final SharedPreferences sharedPreferences;

    public EntrenamientoStorage(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void guardarEntrenamientos(List<Entrenamiento> entrenamientos) {

        StringBuilder nombresStr = new StringBuilder();
        StringBuilder tiposStr = new StringBuilder();

        for (int i = 0; i < entrenamientos.size(); i++) {
            Entrenamiento e = entrenamientos.get(i);
            if (i > 0) {
                nombresStr.append(SEPARATOR);
                tiposStr.append(SEPARATOR);
            }
            nombresStr.append(e.getNombre());
            tiposStr.append(e.getTipo());
        }

        sharedPreferences.edit()
                .putString(KEY_ENTRENAMIENTOS_NOMBRES, nombresStr.toString())
                .putString(KEY_ENTRENAMIENTOS_TIPOS, tiposStr.toString())
                .apply();
    }

    public List<Entrenamiento> cargarEntrenamientos() {
        String nombresStr = sharedPreferences.getString(KEY_ENTRENAMIENTOS_NOMBRES, "");
        String tiposStr = sharedPreferences.getString(KEY_ENTRENAMIENTOS_TIPOS, "");

        if (nombresStr.isEmpty() || tiposStr.isEmpty()) {
            return getEntrenamientosDefault();
        }

        String[] nombres = nombresStr.split(SEPARATOR);
        String[] tipos = tiposStr.split(SEPARATOR);

        List<Entrenamiento> entrenamientos = new ArrayList<>();

        for (int i = 0; i < nombres.length && i < tipos.length; i++) {
            entrenamientos.add(new Entrenamiento(nombres[i], tipos[i]));
        }

        return entrenamientos.isEmpty() ? getEntrenamientosDefault() : entrenamientos;
    }

    private List<Entrenamiento> getEntrenamientosDefault() {
        List<Entrenamiento> defaultList = new ArrayList<>();
        defaultList.add(new Entrenamiento("Extremista a Tope", "Cardio"));
        defaultList.add(new Entrenamiento("Agonia Máxima", "Fuerza"));
        defaultList.add(new Entrenamiento("Entrenament especial", "Yoga"));
        defaultList.add(new Entrenamiento("Força i longitud", "Funcional"));
        return defaultList;
    }
}
