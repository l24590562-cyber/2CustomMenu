package com.example.custommenuview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.core.graphics.toColorInt
import kotlin.concurrent.thread

class CustomViewMenu @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    // Valores que el usuario podrá "llenar" desde su clase
    var tituloMenu: String = "Mi menú"
    private var colorFondo = "#4A90E2".toColorInt()

    // Configuración de los pinceles
    private val paintFondo = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.FILL
    }
    private val paintTexto = Paint().apply {
        color = Color.WHITE
        textSize = 50f
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // 1. Dibujamos el fondo redondeado
        paintFondo.color = colorFondo
        canvas.drawRoundRect(
            0f,0f,width.toFloat(),height.toFloat(),
            25f, 25f, paintFondo
        )

        //2. Dibujamos el texto en el centro del menú
        canvas.drawText(
            tituloMenu,
            (width / 2).toFloat(),
            (height / 2).toFloat() + 15f,
            paintTexto)
    }
    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            performClick()
            iniciarTareaDelChef()
            return true
        }
        return super.onTouchEvent(event)
    }
    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    private fun iniciarTareaDelChef() {
        Thread {
            Thread.sleep(3000)

            post {
                colorFondo = "#F44336".toColorInt()
                tituloMenu = "!Tarea Lista¡"
                invalidate()
            }
        }.start()
    }

    fun configurarMenu(nuevoTitulo: String, colorHex: String) {
        this.tituloMenu = nuevoTitulo
        this.colorFondo = colorHex.toColorInt()
        invalidate()
    }
}
