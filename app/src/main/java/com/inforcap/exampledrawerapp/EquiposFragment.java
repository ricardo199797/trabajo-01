package com.inforcap.exampledrawerapp;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;

public class EquiposFragment extends Fragment {

    // Clase interna para representar un equipo
    private static class Equipo {
        String nombre;
        String descripcion;
        int imagenResId;
        int colorResId; // Nuevo campo para el color

        Equipo(String nombre, String descripcion, int imagenResId, int colorResId) {
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.imagenResId = imagenResId;
            this.colorResId = colorResId;
        }
    }

    private ListView listView;
    private ArrayList<Equipo> listaEquipos;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_equipos, container, false);

        listView = view.findViewById(R.id.listViewEquipos);
        listView.setDivider(null); // Quitar las líneas de separación
        listView.setDividerHeight(0);
        
        // Inicializar datos
        inicializarDatos();

        // Usar el nuevo adaptador personalizado
        EquipoAdapter adapter = new EquipoAdapter(requireContext(), listaEquipos);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view1, position, id) -> {
            Equipo equipoSeleccionado = listaEquipos.get(position);

            // Crear el fragmento de detalle y pasarle los datos
            EquipoDetailFragment detailFragment = new EquipoDetailFragment();
            Bundle args = new Bundle();
            args.putString("nombre_equipo", equipoSeleccionado.nombre);
            args.putString("descripcion_equipo", equipoSeleccionado.descripcion);
            args.putInt("imagen_equipo", equipoSeleccionado.imagenResId);
            args.putInt("color_equipo", equipoSeleccionado.colorResId); // Pasar el color
            detailFragment.setArguments(args);

            // Reemplazar el fragmento actual con el de detalle
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, detailFragment);
            transaction.addToBackStack(null); // Permite volver atrás
            transaction.commit();
        });

        return view;
    }

    // Adaptador personalizado para mostrar las tarjetas
    private class EquipoAdapter extends ArrayAdapter<Equipo> {
        public EquipoAdapter(Context context, ArrayList<Equipo> equipos) {
            super(context, 0, equipos);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_equipo, parent, false);
            }

            Equipo equipoActual = getItem(position);

            ImageView imagen = convertView.findViewById(R.id.item_equipo_imagen);
            TextView nombre = convertView.findViewById(R.id.item_equipo_nombre);

            if (equipoActual != null) {
                imagen.setImageResource(equipoActual.imagenResId);
                nombre.setText(equipoActual.nombre);
            }

            return convertView;
        }
    }

    private void inicializarDatos() {
        listaEquipos = new ArrayList<>();
        listaEquipos.add(new Equipo("Colo-Colo", "Fundado el 19 de abril de 1925, es el club más laureado del fútbol chileno, con 34 títulos de Primera División. Es el único equipo del país en ganar la Copa Libertadores de América, en 1991. Juega como local en el Estadio Monumental David Arellano.", R.drawable.colo_colo, R.color.colo_colo_color));
        listaEquipos.add(new Equipo("Universidad de Chile", "Conocido popularmente como 'La U', es uno de los clubes más grandes y con más hinchas de Chile. En 2011, se coronó campeón invicto de la Copa Sudamericana. Su clásico rival es Colo-Colo.", R.drawable.universidad_de_chile, R.color.u_de_chile_color));
        listaEquipos.add(new Equipo("Universidad Católica", "Apodados 'Los Cruzados', destacan por su exitosa cantera y su moderno estadio. Es uno de los tres grandes del fútbol chileno y ha ganado 16 campeonatos nacionales. Mantiene una fuerte rivalidad con los otros dos grandes.", R.drawable.universidad_catolica, R.color.u_catolica_color));
        listaEquipos.add(new Equipo("Cobreloa", "El 'Gigante del Norte', de la ciudad de Calama, es uno de los equipos más exitosos de provincia. Tuvo una época dorada en los años 80, donde ganó múltiples campeonatos y llegó a dos finales consecutivas de la Copa Libertadores.", R.drawable.cobreloa, R.color.cobreloa_color));
        listaEquipos.add(new Equipo("O'Higgins", "El 'Capo de Provincia' representa a la ciudad de Rancagua. El club vivió su momento más glorioso en 2013, cuando, bajo la dirección de Eduardo Berizzo, consiguió su primer y único título de Primera División, en un campeonato recordado por su emotividad.", R.drawable.ohiggins, R.color.ohiggins_color));
        listaEquipos.add(new Equipo("Unión Española", "Fundado en 1897 por un grupo de inmigrantes españoles, es uno de los clubes más antiguos y tradicionales de Chile. Ha ganado 7 títulos de Primera División y juega en el histórico Estadio Santa Laura, en Santiago.", R.drawable.union_espanola, R.color.union_espanola_color));
    }
}
