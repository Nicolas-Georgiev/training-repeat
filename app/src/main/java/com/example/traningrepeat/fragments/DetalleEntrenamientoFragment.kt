package com.example.traningrepeat.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.traningrepeat.R
import com.example.traningrepeat.entrenamientos.Entrenamiento

class DetalleEntrenamientoFragment : Fragment() {

    private lateinit var ivTipoIcon: ImageView
    private lateinit var tvNombre: TextView
    private lateinit var tvTipo: TextView
    private lateinit var tvDescripcion: TextView

    private var entrenamiento: Entrenamiento? = null

    companion object {
        private const val ARG_ENTRENAMIENTO_NOMBRE = "entrenamiento_nombre"
        private const val ARG_ENTRENAMIENTO_TIPO = "entrenamiento_tipo"

        fun newInstance(entrenamiento: Entrenamiento): DetalleEntrenamientoFragment {
            val fragment = DetalleEntrenamientoFragment()
            val args = Bundle()
            args.putString(ARG_ENTRENAMIENTO_NOMBRE, entrenamiento.getNombre())
            args.putString(ARG_ENTRENAMIENTO_TIPO, entrenamiento.getTipo())
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            val nombre = it.getString(ARG_ENTRENAMIENTO_NOMBRE)
            val tipo = it.getString(ARG_ENTRENAMIENTO_TIPO)
            if (nombre != null && tipo != null) {
                entrenamiento = Entrenamiento(nombre, tipo)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detalle_entrenamiento, container, false)

        initializeViews(view)
        setupData()

        return view
    }

    private fun initializeViews(view: View) {
        ivTipoIcon = view.findViewById(R.id.ivTipoIconDetailFragment)
        tvNombre = view.findViewById(R.id.tvNombreDetailFragment)
        tvTipo = view.findViewById(R.id.tvTipoDetailFragment)
        tvDescripcion = view.findViewById(R.id.tvDescripcionDetailFragment)
    }

    private fun setupData() {
        entrenamiento?.let { ent ->
            tvNombre.text = ent.getNombre()
            tvTipo.text = getString(R.string.tipo_formato, ent.getTipo())

            // Configurar icono
            setIconForTipo(ent.getTipo())

            // Configurar descripción
            setDescripcionForTipo(ent.getTipo())
        }
    }

    private fun setIconForTipo(tipo: String) {
        val iconResource = when (tipo.lowercase()) {
            "cardio" -> R.drawable.correr
            "fuerza" -> R.drawable.lift
            "yoga", "pilates" -> R.drawable.yoga
            "funcional", "crossfit" -> R.drawable.fut
            else -> R.drawable.correr
        }

        ivTipoIcon.setImageResource(iconResource)
    }

    private fun setDescripcionForTipo(tipo: String) {
        val descripcion = when (tipo.lowercase()) {
            "cardio" -> getString(R.string.descripcion_cardio)
            "fuerza" -> getString(R.string.descripcion_fuerza)
            "yoga", "pilates" -> getString(R.string.descripcion_yoga)
            "funcional", "crossfit" -> getString(R.string.descripcion_funcional)
            else -> getString(R.string.descripcion_default)
        }

        tvDescripcion.text = descripcion
    }

    fun updateEntrenamiento(entrenamiento: Entrenamiento) {
        this.entrenamiento = entrenamiento
        if (::tvNombre.isInitialized) {
            setupData()
        }
    }
}
