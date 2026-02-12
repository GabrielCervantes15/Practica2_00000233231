package mx.edu.itson.practica2_00000233231

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Instanciar los elementos
        val lado1=findViewById<EditText>(R.id.etLado1)
        val lado2=findViewById<EditText>(R.id.etLado2)
        val lado3=findViewById<EditText>(R.id.etLado3)
        val btnVerifica=findViewById<Button>(R.id.btnVerificar)
        val tipo=findViewById<TextView>(R.id.tvResultado)


        btnVerifica.setOnClickListener {
            val a=lado1.text.toString().toDoubleOrNull()
            val b=lado2.text.toString().toDoubleOrNull()
            val c=lado3.text.toString().toDoubleOrNull()
            if(a==null || b==null || c==null) {
                tipo.text = "Ingresa datos validos"
            return@setOnClickListener
            }else{
             tipo.text=tipoTriangulo(a,b,c)
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
fun tipoTriangulo(a: Double, b: Double, c: Double): String {
    if(a+b>c){
        if (a == b && b == c) {
            return "Es un triangulo: Equilátero"
        } else if (a == b || b == c || a == c) {
            return  "Es un triangulo: Isósceles"
        } else {
            return "Es un triangulo: Escaleno"
        }

    }else{
        return "No es un triangulo"
    }
}