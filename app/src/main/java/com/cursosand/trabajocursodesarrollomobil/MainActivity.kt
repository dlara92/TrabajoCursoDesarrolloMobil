package com.cursosand.trabajocursodesarrollomobil


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.cursosand.trabajocursodesarrollomobil.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Usamos ViewBinding para acceder al layout sin findViewById
    private lateinit var binding: ActivityMainBinding

    // Diccionario con algunos ingredientes y su aporte nutricional
    private val ingredientesInfo = mapOf(
        "manzana" to "Una manzana mediana (~180g) aporta ~95 kcal, 25g de carbohidratos y 4g de fibra.",
        "banana" to "Un plátano mediano (~120g) aporta ~105 kcal, 27g de carbohidratos y 1.3g de proteína.",
        "zanahoria" to "100g de zanahoria aportan ~41 kcal, 10g de carbohidratos y 3g de fibra.",
        "pollo" to "100g de pechuga de pollo cocida aportan ~165 kcal, 31g de proteína y 3.6g de grasa.",
        "huevo" to "1 huevo grande aporta ~70 kcal, 6g de proteína y 5g de grasa."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflamos el layout con ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Acción al presionar el botón
        binding.btnBuscar.setOnClickListener {
            val ingredienteIngresado = binding.etIngrediente.text.toString().trim().lowercase()

            // Buscamos en el diccionario
            val resultado = ingredientesInfo[ingredienteIngresado]

            if (resultado != null) {
                binding.tvResultado.text = resultado
            } else {
                binding.tvResultado.text = "No tengo información de ese ingrediente "
            }
            }
        }
}