package com.example.traningrepeat.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import androidx.fragment.app.Fragment
import com.example.traningrepeat.R
import com.example.traningrepeat.entrenamientos.Entrenamiento
import com.example.traningrepeat.entrenamientos.EntrenamientoListAdapter
import com.example.traningrepeat.utils.EntrenamientoStorage

class ListaEntrenamientosFragment : Fragment(), EntrenamientoListAdapter.OnItemClickListener {

    private lateinit var listViewEntrenamientos: ListView
    private lateinit var adapter: EntrenamientoListAdapter
    private lateinit var entrenamientos: MutableList<Entrenamiento>
    private lateinit var storage: EntrenamientoStorage

    // Listener para comunicarse con la Activity
    private var listener: OnEntrenamientoSeleccionadoListener? = null

    interface OnEntrenamientoSeleccionadoListener {
        fun onEntrenamientoSeleccionado(entrenamiento: Entrenamiento)
    }

    companion object {
        fun newInstance(): ListaEntrenamientosFragment {
            return ListaEntrenamientosFragment()
        }
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnEntrenamientoSeleccionadoListener) {
            listener = context
        } else {
            throw RuntimeException("$context must implement OnEntrenamientoSeleccionadoListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_lista_entrenamientos, container, false)

        initializeViews(view)
        initializeStorage()
        setupEntrenamientos()
        setupAdapter()

        return view
    }

    private fun initializeViews(view: View) {
        listViewEntrenamientos = view.findViewById(R.id.listViewEntrenamientos)
    }

    private fun initializeStorage() {
        storage = EntrenamientoStorage(requireContext())
    }

    private fun setupEntrenamientos() {
        entrenamientos = storage.cargarEntrenamientos().toMutableList()
    }

    private fun setupAdapter() {
        adapter = EntrenamientoListAdapter(requireContext(), entrenamientos)
        adapter.setOnItemClickListener(this)
        listViewEntrenamientos.adapter = adapter
    }

    override fun onItemClick(entrenamiento: Entrenamiento) {
        // Actualizar selección visual
        adapter.setSelectedEntrenamiento(entrenamiento)

        // Notificar a la Activity
        listener?.onEntrenamientoSeleccionado(entrenamiento)
    }

    fun setSelectedEntrenamiento(entrenamiento: Entrenamiento) {
        adapter.setSelectedEntrenamiento(entrenamiento)
    }

    fun agregarEntrenamiento(entrenamiento: Entrenamiento) {
        entrenamientos.add(entrenamiento)
        adapter.notifyDataSetChanged()
        storage.guardarEntrenamientos(entrenamientos)
    }

    fun getEntrenamientos(): List<Entrenamiento> {
        return entrenamientos
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}
