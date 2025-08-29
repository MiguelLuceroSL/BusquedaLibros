package com.miguel.busquedalibros.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.miguel.busquedalibros.databinding.ActivityDetalleBinding;
import com.miguel.busquedalibros.model.Libro;
import com.miguel.busquedalibros.viewmodel.DetalleActivityViewModel;

public class DetalleActivity extends AppCompatActivity {
    private ActivityDetalleBinding binding;
    private DetalleActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(DetalleActivityViewModel.class);

        // recibir el libro desde el intent
        Libro libro = (Libro) getIntent().getSerializableExtra("libro");
        viewModel.setLibro(libro);

        // observar y mostrar
        viewModel.getLibro().observe(this, l -> {
            if (l != null) {
                binding.tvTitulo.setText("Título: "+l.getTitulo());
                binding.tvAutor.setText("Autor: "+l.getAutor());
                binding.tvDescripcion.setText("Descripción: "+l.getDescripcion());
                binding.tvPaginas.setText("Páginas: " + l.getPaginas());
                binding.tvGenero.setText("Género: " + l.getGenero());
            }
        });
    }
}
