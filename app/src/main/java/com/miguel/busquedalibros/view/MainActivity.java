package com.miguel.busquedalibros.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.miguel.busquedalibros.databinding.ActivityMainBinding;
import com.miguel.busquedalibros.viewmodel.MainActivityViewModel;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MainActivityViewModel.class);

        binding.btnBuscar.setOnClickListener(v -> {
            String titulo = binding.etTitulo.getText().toString();
            viewModel.buscarLibro(titulo);
        });

        // Observadores
        viewModel.getLibroEncontrado().observe(this, libro -> {
            Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
            intent.putExtra("libro", libro);
            startActivity(intent);
        });

        viewModel.getMensajeError().observe(this, msg -> {
            binding.etTitulo.setError(msg);
        });
    }
}