package com.example.leiohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etResistencia = findViewById<EditText>(R.id.et_resistencia)
        val etCorrente = findViewById<EditText>(R.id.et_corrente)
        val btnCalcular = findViewById<Button>(R.id.btn_calcular)
        val tvResultado = findViewById<TextView>(R.id.tv_resultado)

        btnCalcular.setOnClickListener {
            val textoR = etResistencia.text.toString()
            val textoI = etCorrente.text.toString()

            if (textoR.isNotEmpty() && textoI.isNotEmpty()) {

                val resistencia = textoR.toDouble()
                val corrente = textoI.toDouble()

                val voltagem = resistencia * corrente

                tvResultado.text = "Voltagem: %.2f V".format(voltagem)

            } else {
                etResistencia.error = "Preencha este valor"
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
