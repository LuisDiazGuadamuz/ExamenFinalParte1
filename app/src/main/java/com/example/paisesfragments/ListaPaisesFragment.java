package com.example.paisesfragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ListaPaisesFragment extends Fragment {

    private OnPaisSeleccionadoListener listener;

    private final String[] paises = {
            "Costa Rica",
            "México",
            "Argentina",
            "España",
            "Japón",
            "Canadá"
    };

    private final String[] capitales = {
            "San José",
            "Ciudad de México",
            "Buenos Aires",
            "Madrid",
            "Tokio",
            "Ottawa"
    };

    private final String[] continentes = {
            "América",
            "América",
            "América",
            "Europa",
            "Asia",
            "América"
    };

    private final String[] idiomas = {
            "Español",
            "Español",
            "Español",
            "Español",
            "Japonés",
            "Inglés y francés"
    };

    public interface OnPaisSeleccionadoListener {
        void onPaisSeleccionado(String nombre, String capital, String continente, String idioma);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnPaisSeleccionadoListener) {
            listener = (OnPaisSeleccionadoListener) context;
        } else {
            throw new RuntimeException(context + " debe implementar OnPaisSeleccionadoListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_lista_paises, container, false);

        ListView listViewPaises = view.findViewById(R.id.listViewPaises);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                R.layout.item_pais,
                paises
        );

        listViewPaises.setAdapter(adapter);

        listViewPaises.setOnItemClickListener((parent, itemView, position, id) -> {
            if (listener != null) {
                listener.onPaisSeleccionado(
                        paises[position],
                        capitales[position],
                        continentes[position],
                        idiomas[position]
                );
            }
        });

        return view;
    }
}
