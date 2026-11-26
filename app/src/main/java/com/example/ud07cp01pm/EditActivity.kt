package com.example.ud07cp01pm

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.example.ud07cp01pm.databinding.ActivityEditBinding
import com.example.ud07cp01pm.model.Pelicula

class EditActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PELICULA = "extra_pelicula"
        const val EXTRA_ID = "extra_id"
        const val EXTRA_TITULO = "extra_titulo"
    }

    private lateinit var binding: ActivityEditBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val pelicula = IntentCompat.getSerializableExtra(intent, EXTRA_PELICULA, Pelicula::class.java)
            ?: run { finish(); return }

        binding.toolbar.title = getString(R.string.titulo_editar)
        binding.ivPoster.setImageResource(pelicula.imagen)
        binding.etTitulo.setText(pelicula.titulo)

        binding.btnCambiar.setOnClickListener {
            val nuevo = binding.etTitulo.text.toString().trim()
            if (nuevo.isEmpty()) {
                binding.etTitulo.error = getString(R.string.error_titulo_vacio)
                return@setOnClickListener
            }
            val data = Intent()
                .putExtra(EXTRA_ID, pelicula.id)
                .putExtra(EXTRA_TITULO, nuevo)
            setResult(RESULT_OK, data)
            finish()
        }

        binding.btnCancelar.setOnClickListener { finish() }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}