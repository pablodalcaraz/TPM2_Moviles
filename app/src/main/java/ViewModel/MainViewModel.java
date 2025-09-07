package ViewModel;

import android.hardware.lights.LightState;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import Model.Libro;

public class MainViewModel extends ViewModel {
    private MutableLiveData<Libro> libroEncontrado = new MutableLiveData<>();
    private List<Libro> libros;

    public MainViewModel() {
        libros = new ArrayList<>();
        libros.add(new Libro("El Principito", "Antoine de Saint-Exupéry", 96, 1943,
                             Arrays.asList("Fantacía", "Aventura"),
                "El rpincipito, es un cuento poético"));

    }

public void buscarLibro(String titulo) {
    for (Libro l : libros) {
        if (l.getTitulo().equalsIgnoreCase(titulo)) {
            libroEncontrado.setValue(l);
            return;
        }
    }
    libroEncontrado.setValue(null);
}
public LiveData<Libro> getLibroEncontrado() {
    return libroEncontrado;
}

}