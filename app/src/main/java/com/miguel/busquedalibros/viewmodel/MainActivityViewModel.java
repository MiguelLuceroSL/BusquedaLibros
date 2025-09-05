package com.miguel.busquedalibros.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.miguel.busquedalibros.model.Libro;
import com.miguel.busquedalibros.repository.LibroRepository;

import java.util.ArrayList;
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {
    private final MutableLiveData<List<Libro>> librosFiltrados = new MutableLiveData<>();
    private final MutableLiveData<String> mensajeError = new MutableLiveData<>();
    private final LibroRepository repo = LibroRepository.getInstance();

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
        librosFiltrados.setValue(repo.getListaLibros()); // inicializa con todos
    }

    public LiveData<List<Libro>> getLibrosFiltrados() {
        return librosFiltrados;
    }

    public LiveData<String> getMensajeError() {
        return mensajeError;
    }

    // 🔎 Búsqueda dinámica
    public void filtrarLibros(String query) {
        List<Libro> todos = repo.getListaLibros();

        if (query == null || query.isEmpty()) {
            librosFiltrados.setValue(todos); // muestra todo si está vacío
        } else {
            List<Libro> filtrados = new ArrayList<>();
            for (Libro l : todos) {
                if (l.getTitulo().toLowerCase().contains(query.toLowerCase())) {
                    filtrados.add(l);
                }
            }

            librosFiltrados.setValue(filtrados);

            if (filtrados.isEmpty()) {
                mensajeError.setValue("No se encontró ningún libro");
            } else {
                mensajeError.setValue(null);
            }
        }
    }
}
