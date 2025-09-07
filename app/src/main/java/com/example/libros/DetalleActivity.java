package com.example.libros;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

import com.example.libros.databinding.ActivityDetalleBinding;

import Model.Libro;

public class DetalleActivity extends AppCompatActivity {
    private ActivityDetalleBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Manejar el botón de retroceso
        binding.btnBack.setOnClickListener(v -> finish());

        Libro libro = (Libro) getIntent().getSerializableExtra("libro");
        if (libro != null) {
            binding.tvTitulo.setText(libro.getTitulo());
            binding.tvAutor.setText(libro.getAutor());
            binding.tvPaginas.setText("Páginas: " + libro.getPaginas());
            binding.tvAnio.setText("Año: " + libro.getAnio());
            binding.tvGeneros.setText("Genero:"+libro.getGeneros());
            binding.tvDescripcion.setText(libro.getDescripcion());


            Log.d("DetalleActivity", "Descripción recibida: " + libro.getDescripcion());
        }
    }
}