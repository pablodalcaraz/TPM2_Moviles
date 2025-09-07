package ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import Model.Libro;

public class DetalleViewModel extends ViewModel {
    private final MutableLiveData<Libro> libro = new MutableLiveData<>();

    public void setLibro(Libro nuevoLibro) {
        libro.setValue(nuevoLibro);
    }

    public LiveData<Libro> getLibro() {
        return libro;
    }
}