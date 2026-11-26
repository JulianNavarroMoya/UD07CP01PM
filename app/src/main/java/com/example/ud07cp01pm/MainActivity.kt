package com.example.ud07cp01pm

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ud07cp01pm.adapter.PeliculaAdapter
import com.example.ud07cp01pm.databinding.ActivityMainBinding
import com.example.ud07cp01pm.model.Pelicula
import com.example.ud07cp01pm.provider.PeliculaProvider

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val adapter = PeliculaAdapter(
        onClick = { abrirDetalle(it) },
        onLongClick = { view, pelicula -> mostrarMenu(view, pelicula) }
    )

    // Recibe el resultado de EditActivity y actualiza el título en la lista
    private val editarLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val id = result.data?.getIntExtra(EditActivity.EXTRA_ID, -1) ?: -1
            val titulo = result.data?.getStringExtra(EditActivity.EXTRA_TITULO)
            if (id != -1 && titulo != null) {
                adapter.actualizarTitulo(id, titulo)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.title = getString(R.string.app_name)

        binding.rvPeliculas.layoutManager = LinearLayoutManager(this)
        binding.rvPeliculas.adapter = adapter

        binding.swipeRefresh.setOnRefreshListener {
            recargar()
            binding.swipeRefresh.isRefreshing = false
        }

        recargar()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_recargar -> {
            recargar()
            true
        }
        R.id.action_limpiar -> {
            confirmarLimpiar()
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    private fun recargar() {
        adapter.recargar(PeliculaProvider.listaCarga)
        Toast.makeText(this, R.string.lista_recargada, Toast.LENGTH_SHORT).show()
    }

    private fun mostrarMenu(view: View, pelicula: Pelicula) {
        val popup = PopupMenu(this, view)
        popup.menuInflater.inflate(R.menu.menu_pelicula, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_editar -> {
                    abrirEditar(pelicula)
                    true
                }
                R.id.action_eliminar -> {
                    confirmarEliminar(pelicula)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun abrirDetalle(pelicula: Pelicula) {
        val intent = Intent(this, DetailActivity::class.java)
            .putExtra(DetailActivity.EXTRA_PELICULA, pelicula)
        startActivity(intent)
    }

    private fun abrirEditar(pelicula: Pelicula) {
        val intent = Intent(this, EditActivity::class.java)
            .putExtra(EditActivity.EXTRA_PELICULA, pelicula)
        editarLauncher.launch(intent)
    }

    private fun confirmarEliminar(pelicula: Pelicula) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.confirmar_eliminar_titulo, pelicula.titulo))
            .setMessage(getString(R.string.confirmar_eliminar_msg, pelicula.titulo))
            .setNegativeButton(R.string.cancelar, null)
            .setPositiveButton(R.string.aceptar) { _, _ -> adapter.eliminar(pelicula) }
            .show()
    }

    private fun confirmarLimpiar() {
        AlertDialog.Builder(this)
            .setTitle(R.string.confirmar_limpiar_titulo)
            .setMessage(R.string.confirmar_limpiar_msg)
            .setNegativeButton(R.string.cancelar, null)
            .setPositiveButton(R.string.aceptar) { _, _ ->
                adapter.limpiar()
                Toast.makeText(this, R.string.lista_eliminada, Toast.LENGTH_SHORT).show()
            }
            .show()
    }
}