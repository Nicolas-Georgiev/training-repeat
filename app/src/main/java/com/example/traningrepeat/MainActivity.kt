package com.example.traningrepeat

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.traningrepeat.entrenamientos.Entrenamiento
import com.example.traningrepeat.fragments.DetalleEntrenamientoFragment
import com.example.traningrepeat.fragments.EmptyDetailFragment
import com.example.traningrepeat.fragments.ListaEntrenamientosFragment

class MainActivity : AppCompatActivity(), ListaEntrenamientosFragment.OnEntrenamientoSeleccionadoListener {

    private var isLandscape = false
    private var listaFragment: ListaEntrenamientosFragment? = null
    private var detalleFragment: DetalleEntrenamientoFragment? = null
    private var entrenamientoSeleccionado: Entrenamiento? = null

    companion object {
        private const val KEY_SELECTED_ENTRENAMIENTO_NOMBRE = "selected_entrenamiento_nombre"
        private const val KEY_SELECTED_ENTRENAMIENTO_TIPO = "selected_entrenamiento_tipo"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupActionBar()

        // Verificar orientación
        isLandscape = findViewById<View>(R.id.fragment_detalle_container) != null

        // Restaurar selección si existe
        restoreSelectedEntrenamiento(savedInstanceState)

        // Configurar fragments según orientación
        setupInitialFragments(savedInstanceState)
    }

    private fun setupActionBar() {
        supportActionBar?.apply {
            title = "Training Repeat"
            setDisplayShowTitleEnabled(true)
        }
    }

    private fun restoreSelectedEntrenamiento(savedInstanceState: Bundle?) {
        if (savedInstanceState != null) {
            val nombre = savedInstanceState.getString(KEY_SELECTED_ENTRENAMIENTO_NOMBRE)
            val tipo = savedInstanceState.getString(KEY_SELECTED_ENTRENAMIENTO_TIPO)

            if (nombre != null && tipo != null) {
                entrenamientoSeleccionado = Entrenamiento(nombre, tipo)
            }
        }
    }

    private fun setupInitialFragments(savedInstanceState: Bundle?) {
        // Siempre crear un nuevo fragment para evitar problemas de rotación
        listaFragment = ListaEntrenamientosFragment.newInstance()

        if (isLandscape) {
            // Modo landscape: dos fragmentos lado a lado
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_lista_container, listaFragment!!)
                .commit()

            // Si había un entrenamiento seleccionado, mostrarlo en el panel derecho
            if (entrenamientoSeleccionado != null) {
                detalleFragment = DetalleEntrenamientoFragment.newInstance(entrenamientoSeleccionado!!)
                supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.fragment_detalle_container, detalleFragment!!)
                    .commit()

                // Actualizar selección en la lista después de que se cargue
                listaFragment!!.view?.post {
                    listaFragment!!.setSelectedEntrenamiento(entrenamientoSeleccionado!!)
                }
            } else {
                // Fragment de detalle vacío inicialmente
                val emptyFragment = EmptyDetailFragment.newInstance()
                supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.fragment_detalle_container, emptyFragment)
                    .commit()
            }
        } else {
            // Modo portrait: un solo fragment
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_container, listaFragment!!)
                .commit()

            // Si había un entrenamiento seleccionado y venimos de rotación, mostrar detalle
            if (entrenamientoSeleccionado != null && savedInstanceState != null) {
                detalleFragment = DetalleEntrenamientoFragment.newInstance(entrenamientoSeleccionado!!)
                supportFragmentManager
                    .beginTransaction()
                    .replace(R.id.fragment_container, detalleFragment!!)
                    .addToBackStack("lista")
                    .commit()
            } else if (entrenamientoSeleccionado != null) {
                // Solo actualizar selección visual si no venimos de rotación
                listaFragment!!.view?.post {
                    listaFragment!!.setSelectedEntrenamiento(entrenamientoSeleccionado!!)
                }
            }
        }
    }

    override fun onEntrenamientoSeleccionado(entrenamiento: Entrenamiento) {
        entrenamientoSeleccionado = entrenamiento

        if (isLandscape) {
            // En landscape, mostrar detalle en panel derecho
            detalleFragment = DetalleEntrenamientoFragment.newInstance(entrenamiento)
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_detalle_container, detalleFragment!!)
                .commit()
        } else {
            // En portrait, navegar al fragment de detalle
            detalleFragment = DetalleEntrenamientoFragment.newInstance(entrenamiento)
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_container, detalleFragment!!)
                .addToBackStack("lista")
                .commit()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_add_entrenamiento -> {
                showAddEntrenamientoDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showAddEntrenamientoDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_entrenamiento, null)

        val etNombre = dialogView.findViewById<EditText>(R.id.etNombreEntrenamiento)
        val spinnerTipo = dialogView.findViewById<Spinner>(R.id.spinnerTipoEntrenamiento)

        // Configurar el spinner con tipos de entrenamiento
        val tipos = resources.getStringArray(R.array.tipos_entrenamiento)
        val adapterSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_item, tipos)
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTipo.adapter = adapterSpinner

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        dialogView.findViewById<android.widget.Button>(R.id.btnCancelar).setOnClickListener {
            dialog.dismiss()
        }

        dialogView.findViewById<android.widget.Button>(R.id.btnGuardar).setOnClickListener {
            val nombre = etNombre.text?.toString()?.trim()
            val tipoSeleccionado = spinnerTipo.selectedItem?.toString()?.trim()

            when {
                nombre.isNullOrEmpty() -> {
                    etNombre.error = getString(R.string.error_nombre_vacio)
                    return@setOnClickListener
                }
                tipoSeleccionado.isNullOrEmpty() -> {
                    Toast.makeText(this, getString(R.string.error_tipo_vacio), Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                else -> {
                    val nuevoEntrenamiento = Entrenamiento(nombre, tipoSeleccionado)
                    agregarEntrenamiento(nuevoEntrenamiento)
                    dialog.dismiss()
                    Toast.makeText(this, getString(R.string.entrenamiento_guardado), Toast.LENGTH_SHORT).show()
                }
            }
        }

        dialog.show()
    }

    private fun agregarEntrenamiento(entrenamiento: Entrenamiento) {
        listaFragment?.agregarEntrenamiento(entrenamiento)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        // Guardar la selección actual
        entrenamientoSeleccionado?.let { entrenamiento ->
            outState.putString(KEY_SELECTED_ENTRENAMIENTO_NOMBRE, entrenamiento.getNombre())
            outState.putString(KEY_SELECTED_ENTRENAMIENTO_TIPO, entrenamiento.getTipo())
        }
    }
}
