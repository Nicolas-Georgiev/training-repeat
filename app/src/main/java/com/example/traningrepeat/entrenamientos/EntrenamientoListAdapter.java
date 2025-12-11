package com.example.traningrepeat.entrenamientos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.traningrepeat.R;

import java.util.List;

public class EntrenamientoListAdapter extends BaseAdapter {

    public interface OnItemClickListener {
        void onItemClick(Entrenamiento entrenamiento);
    }

    private final Context context;
    private List<Entrenamiento> entrenamientos;
    private final LayoutInflater inflater;
    private OnItemClickListener listener;
    private Entrenamiento selectedEntrenamiento;

    public EntrenamientoListAdapter(Context context, List<Entrenamiento> entrenamientos) {
        this.context = context;
        this.entrenamientos = entrenamientos;
        this.inflater = LayoutInflater.from(context);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @Override
    public int getCount() {
        return entrenamientos != null ? entrenamientos.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return entrenamientos.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_entrenamiento, parent, false);
            holder = new ViewHolder();
            holder.itemLayout = convertView.findViewById(R.id.itemEntrenamiento);
            holder.ivTipoIcon = convertView.findViewById(R.id.ivTipoIcon);
            holder.tvNombre = convertView.findViewById(R.id.tvNombre);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Entrenamiento entrenamiento = entrenamientos.get(position);
        holder.tvNombre.setText(entrenamiento.getNombre());

        // Configurar icono según el tipo de entrenamiento
        setIconForTipo(holder.ivTipoIcon, entrenamiento.getTipo());

        // Configurar selección visual
        boolean isSelected = selectedEntrenamiento != null &&
                           selectedEntrenamiento.getNombre().equals(entrenamiento.getNombre()) &&
                           selectedEntrenamiento.getTipo().equals(entrenamiento.getTipo());

        if (isSelected) {
            holder.itemLayout.setBackgroundColor(0x4D2196F3); // Azul semitransparente
        } else {
            holder.itemLayout.setBackgroundColor(0x00000000); // Transparente
        }

        // Configurar click listener
        if (listener != null) {
            holder.itemLayout.setOnClickListener(v -> listener.onItemClick(entrenamiento));
        }

        return convertView;
    }

    private void setIconForTipo(ImageView imageView, String tipo) {
        int iconResource;

        if (tipo == null) {
            iconResource = R.drawable.correr;
        } else {
            switch (tipo.toLowerCase()) {
                case "cardio":
                    iconResource = R.drawable.correr;
                    break;
                case "fuerza":
                    iconResource = R.drawable.lift;
                    break;
                case "yoga":
                case "pilates":
                    iconResource = R.drawable.yoga;
                    break;
                case "funcional":
                case "crossfit":
                    iconResource = R.drawable.fut;
                    break;
                default:
                    iconResource = R.drawable.correr;
                    break;
            }
        }

        imageView.setImageResource(iconResource);
    }

    public void updateData(List<Entrenamiento> nuevosEntrenamientos) {
        this.entrenamientos = nuevosEntrenamientos;
        notifyDataSetChanged();
    }

    public void addEntrenamiento(Entrenamiento entrenamiento) {
        if (entrenamientos != null) {
            entrenamientos.add(entrenamiento);
            notifyDataSetChanged();
        }
    }

    public void setSelectedEntrenamiento(Entrenamiento entrenamiento) {
        this.selectedEntrenamiento = entrenamiento;
        notifyDataSetChanged();
    }

    public Entrenamiento getSelectedEntrenamiento() {
        return selectedEntrenamiento;
    }

    public void clearSelection() {
        this.selectedEntrenamiento = null;
        notifyDataSetChanged();
    }

    static class ViewHolder {
        LinearLayout itemLayout;
        ImageView ivTipoIcon;
        TextView tvNombre;
    }
}
