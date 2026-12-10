package es.iesoretania.navigationdrawer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import es.iesoretania.navigationdrawer.databinding.FragmentInicioBinding

// Destino inicial del gráfico (app:startDestination).
// Patrón de ViewBinding en fragmentos (Tema 5)
class InicioFragment : Fragment() {

    // El binding solo existe mientras existe la vista del fragmento
    private var _binding: FragmentInicioBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInicioBinding.inflate(inflater, container, false)
        return binding.root
    }

    // Se destruye la vista: soltamos el binding para no retener vistas en memoria
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
