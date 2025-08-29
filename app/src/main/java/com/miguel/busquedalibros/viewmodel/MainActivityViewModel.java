package com.miguel.busquedalibros.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.miguel.busquedalibros.model.Libro;
import com.miguel.busquedalibros.repository.LibroRepository;

public class MainActivityViewModel extends AndroidViewModel {
    private MutableLiveData<Libro> libroEncontrado = new MutableLiveData<>();
    private MutableLiveData<String> mensajeError = new MutableLiveData<>();

    private LibroRepository repo = LibroRepository.getInstance();

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Libro> getLibroEncontrado() {
        return libroEncontrado;
    }

    public LiveData<String> getMensajeError() {
        return mensajeError;
    }

    public void buscarLibro(String titulo) {
        if (titulo == null || titulo.isEmpty()) {
            mensajeError.setValue("Debe ingresar un título");
            return;
        }

        Libro libro = repo.buscarLibro(titulo);
        if (libro != null) {
            libroEncontrado.setValue(libro);
        } else {
            mensajeError.setValue("No se encontró el libro");
        }
    }
}
