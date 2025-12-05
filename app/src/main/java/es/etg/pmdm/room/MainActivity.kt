package es.etg.pmdm.room

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        companion object {
            lateinit var database: ClienteDatabase
            const val DATABASE_NAME = "clietne-db"
        }
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            MainActivity.database =  Room.databaseBuilder(this,
                ClienteDatabase::class.java,
                DATABASE_NAME).build()
        }
        fun guardar(view: View){

            val nombre: String = binding.tvNombre.text.toString()
            val apellidos: String = binding.tvApellidos.text.toString()
            val cliente = ClienteEntity(0, nombre,apellidos);
            val clienteDao = database.clienteDao()

            clienteDao.insert(cliente)

        }

        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}