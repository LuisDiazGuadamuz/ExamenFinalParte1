package com.example.paisesfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetallePaisFragment extends Fragment {

    private static final String ARG_NOMBRE = "nombre";
    private static final String ARG_CAPITAL = "capital";
    private static final String ARG_CONTINENTE = "continente";
    private static final String ARG_IDIOMA = "idioma";

    public static DetallePaisFragment newInstance(
            String nombre,
            String capital,
            String continente,
            String idioma
    ) {
        DetallePaisFragment fragment = new DetallePaisFragment();

        Bundle args = new Bundle();
        args.putString(ARG_NOMBRE, nombre);
        args.putString(ARG_CAPITAL, capital);
        args.putString(ARG_CONTINENTE, continente);
        args.putString(ARG_IDIOMA, idioma);

        fragment.setArguments(args);

        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_detalle_pais, container, false);

        TextView txtNombrePais = view.findViewById(R.id.txtNombrePais);
        TextView txtCapital = view.findViewById(R.id.txtCapital);
        TextView txtContinente = view.findViewById(R.id.txtContinente);
        TextView txtIdioma = view.findViewById(R.id.txtIdioma);
        Button btnVolver = view.findViewById(R.id.btnVolver);

        Bundle args = getArguments();

        if (args != null) {
            txtNombrePais.setText(args.getString(ARG_NOMBRE));
            txtCapital.setText("Capital: " + args.getString(ARG_CAPITAL));
            txtContinente.setText("Continente: " + args.getString(ARG_CONTINENTE));
            txtIdioma.setText("Idioma principal: " + args.getString(ARG_IDIOMA));
        }

        btnVolver.setOnClickListener(v -> {
            requireActivity()
                    .getSupportFragmentManager()
                    .popBackStack();
        });

        return view;
    }
}
