package com.miguel.busquedalibros.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.miguel.busquedalibros.databinding.ActivityMainBinding;
import com.miguel.busquedalibros.model.Libro;
import com.miguel.busquedalibros.viewmodel.MainActivityViewModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainActivityViewModel viewModel;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MainActivityViewModel.class);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, new ArrayList<>());
        binding.etTitulo.setAdapter(adapter);
        binding.etTitulo.setThreshold(1);

        // Observa la lista filtrada
        viewModel.getLibrosFiltrados().observe(this, libros -> {
            adapter.clear();
            for (Libro l : libros) {
                adapter.add(l.getTitulo());
            }
            adapter.notifyDataSetChanged();
        });

        // Observa mensajes de error
        viewModel.getMensajeError().observe(this, msg -> {
            if (msg != null) {
                binding.etTitulo.setError(msg);
            }
        });

        // Actualiza las sugerencias mientras escribe
        binding.etTitulo.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.filtrarLibros(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Cuando selecciona un libro de las sugerencias
        binding.etTitulo.setOnItemClickListener((parent, view, position, id) -> {
            String tituloSeleccionado = adapter.getItem(position);

            // 🚀 Abrir detalle del libro seleccionado
            for (Libro l : viewModel.getLibrosFiltrados().getValue()) {
                if (l.getTitulo().equalsIgnoreCase(tituloSeleccionado)) {
                    Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
                    intent.putExtra("libro", l);
                    startActivity(intent);
                    break;
                }
            }
        });
    }
}