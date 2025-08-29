package com.miguel.busquedalibros.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.miguel.busquedalibros.model.Libro;

public class DetalleActivityViewModel extends AndroidViewModel {
    private MutableLiveData<Libro> libro = new MutableLiveData<>();

    public DetalleActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void setLibro(Libro libro) {
        this.libro.setValue(libro);
    }

    public LiveData<Libro> getLibro() {
        return libro;
    }
}
