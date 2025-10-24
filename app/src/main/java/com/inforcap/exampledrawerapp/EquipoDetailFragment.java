package com.inforcap.exampledrawerapp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class EquipoDetailFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_equipo_detail, container, false);

        LinearLayout headerLayout = view.findViewById(R.id.equipo_header);
        ImageView imagenImageView = view.findViewById(R.id.equipo_imagen);
        TextView nombreTextView = view.findViewById(R.id.equipo_nombre);
        TextView descripcionTextView = view.findViewById(R.id.equipo_descripcion);

        // Recibir los argumentos
        Bundle args = getArguments();
        if (args != null) {
            String nombre = args.getString("nombre_equipo");
            String descripcion = args.getString("descripcion_equipo");
            int imagenResId = args.getInt("imagen_equipo");
            int colorResId = args.getInt("color_equipo"); // Recibir el ID del color

            nombreTextView.setText(nombre);
            descripcionTextView.setText(descripcion);
            
            if (imagenResId != 0) {
                imagenImageView.setImageResource(imagenResId);
            }

            if (colorResId != 0) {
                headerLayout.setBackgroundColor(ContextCompat.getColor(requireContext(), colorResId));
            }
        }

        return view;
    }
}
