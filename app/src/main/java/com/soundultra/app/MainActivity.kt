
package com.soundultra.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val fundo = Color.rgb(15, 15, 15)
        val vermelho = Color.rgb(255, 35, 55)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(fundo)
        }

        val titulo = TextView(this).apply {
            text = "SOUNDULTRA"
            textSize = 32f
            setTextColor(vermelho)
            gravity = Gravity.CENTER
        }

        val subtitulo = TextView(this).apply {
            text = "Sinta o som. Viva a música."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val tocar = Button(this).apply {
            text = "▶  MINHAS MÚSICAS"
            setTextColor(Color.WHITE)
            setBackgroundColor(vermelho)
        }

        val favoritos = Button(this).apply {
            text = "♥  FAVORITOS"
        }

        layout.addView(titulo)
        layout.addView(subtitulo)
        layout.addView(tocar)
        layout.addView(favoritos)

        setContentView(layout)
    }
}
