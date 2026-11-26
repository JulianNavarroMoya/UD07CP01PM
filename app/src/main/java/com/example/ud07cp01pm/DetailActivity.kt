package com.example.ud07cp01pm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.example.ud07cp01pm.databinding.ActivityDetailBinding
import com.example.ud07cp01pm.model.Pelicula

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PELICULA = "extra_pelicula"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val pelicula = IntentCompat.getSerializableExtra(intent, EXTRA_PELICULA, Pelicula::class.java)
            ?: run { finish(); return }

        binding.toolbar.title = pelicula.titulo
        binding.ivPoster.setImageResource(pelicula.imagen)
        binding.tvTitulo.text = pelicula.titulo
        binding.tvDescripcion.text = pelicula.descripcion
        binding.tvAnio.text = getString(R.string.anio_fmt, pelicula.anio)
        binding.tvDuracion.text = getString(R.string.duracion_fmt, pelicula.duracion)
        binding.tvNacionalidad.text = getString(R.string.nacionalidad_fmt, pelicula.nacionalidad)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}