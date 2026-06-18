package com.example.paisesfragments;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity implements ListaPaisesFragment.OnPaisSeleccionadoListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cargarFragment(new ListaPaisesFragment());
    }

    private void cargarFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.contenedorFragment, fragment)
                .commit();
    }

    @Override
    public void onPaisSeleccionado(String nombre, String capital, String continente, String idioma) {
        DetallePaisFragment detalleFragment = DetallePaisFragment.newInstance(
                nombre,
                capital,
                continente,
                idioma
        );

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.contenedorFragment, detalleFragment)
                .addToBackStack(null)
                .commit();
    }
}