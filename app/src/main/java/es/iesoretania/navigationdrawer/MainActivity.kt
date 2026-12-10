package es.iesoretania.navigationdrawer

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import es.iesoretania.navigationdrawer.databinding.ActivityMainBinding
import es.iesoretania.navigationdrawer.databinding.NavHeaderBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // El NavController es el que cambia de pantalla (de fragmento)
    private lateinit var navController: NavController

    // Dice cuáles son los destinos principales y qué menú lateral se abre desde ellos
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ---------- Insets (proyecto base del Tema 2) ----------
        // 16dp extra convertidos a píxeles según la densidad de la pantalla
        val extra = (16 * resources.displayMetrics.density).toInt()
        // Se aplican al CONTENIDO (binding.main), no al DrawerLayout:
        // el NavigationView ya gestiona sus propios insets
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { vista, insets ->
            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            vista.setPadding(
                barras.left + extra, barras.top + extra,
                barras.right + extra, barras.bottom + extra
            )
            // CONSUMED: los insets ya están aplicados, no se pasan a las vistas hijas
            WindowInsetsCompat.CONSUMED
        }

        // ---------- 1. El NavController ----------
        // Lo obtenemos a través del NavHostFragment del layout
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // ---------- 2. Destinos principales + DrawerLayout ----------
        // En estos tres destinos la barra muestra el botón ☰ (abre el menú)
        // en lugar de la flecha Arriba
        appBarConfiguration = AppBarConfiguration(
            setOf(R.id.inicioFragment, R.id.galeriaFragment, R.id.ajustesFragment),
            binding.drawerLayout
        )

        // ---------- 3. La barra de la app ----------
        // La Toolbar pasa a ser la barra de la app y muestra el android:label del destino
        setSupportActionBar(binding.toolbar)
        setupActionBarWithNavController(navController, appBarConfiguration)

        // ---------- 4. El menú lateral ----------
        // Al pulsar un elemento: navega al destino con su MISMO id,
        // lo marca como seleccionado y cierra el menú. Todo en una línea
        binding.navView.setupWithNavController(navController)

        // ---------- 5. La cabecera (opcional) ----------
        // La cabecera NO está dentro de ActivityMainBinding: tiene su propio binding
        // (NavHeaderBinding) que enlazamos a la vista ya inflada por el NavigationView
        val cabecera = NavHeaderBinding.bind(binding.navView.getHeaderView(0))
        cabecera.tvNombre.text = getString(R.string.nombre_usuario)

        // ---------- 6. El botón Atrás ----------
        // Si el menú está abierto, Atrás lo cierra (en vez de salir de la app)
        val cerrarMenu = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                binding.drawerLayout.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, cerrarMenu)

        // El callback solo está activo mientras el menú está abierto
        binding.drawerLayout.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerOpened(drawerView: View) {
                cerrarMenu.isEnabled = true
            }

            override fun onDrawerClosed(drawerView: View) {
                cerrarMenu.isEnabled = false
            }
        })
    }

    // ---------- 7. El botón ☰ de la barra ----------
    // Delega en el NavController: en un destino principal abre el menú lateral;
    // en los demás, vuelve atrás. SIN ESTE MÉTODO EL BOTÓN ☰ NO HACE NADA
    override fun onSupportNavigateUp(): Boolean =
        navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
}
