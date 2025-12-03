package com.example.mileniummanager

import android.content.Context
import android.graphics.Matrix
import android.graphics.PointF
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import kotlin.math.min

class TouchImageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : AppCompatImageView(context, attrs, defStyleAttr), View.OnTouchListener {

    private var matrix: Matrix = Matrix()
    private var savedMatrix: Matrix = Matrix()
    private var mode = NONE
    private var start = PointF()
    
    // Detectores de gestos
    private var scaleDetector: ScaleGestureDetector
    private var gestureDetector: GestureDetector
    
    private var initialized = false

    companion object {
        const val NONE = 0
        const val DRAG = 1
        const val ZOOM = 2
    }

    init {
        super.setClickable(true)
        scaleDetector = ScaleGestureDetector(context, ScaleListener())
        gestureDetector = GestureDetector(context, DoubleTapListener())
        matrix.setTranslate(0f, 0f)
        imageMatrix = matrix
        scaleType = ScaleType.MATRIX
        setOnTouchListener(this)
    }

    override fun setImageDrawable(drawable: Drawable?) {
        super.setImageDrawable(drawable)
        if (width > 0 && height > 0) {
            fitImageToView()
        } else {
            initialized = false
        }
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        if (!initialized || changed) {
            fitImageToView()
            initialized = true
        }
    }

    // Ajustar imagen al centro
    fun fitImageToView() {
        val d = drawable ?: return
        val viewWidth = width.toFloat()
        val viewHeight = height.toFloat()
        val drawableWidth = d.intrinsicWidth.toFloat()
        val drawableHeight = d.intrinsicHeight.toFloat()

        if (drawableWidth <= 0 || drawableHeight <= 0) return

        val scaleX = viewWidth / drawableWidth
        val scaleY = viewHeight / drawableHeight
        val scale = min(scaleX, scaleY)

        val redundantYSpace = viewHeight - (scale * drawableHeight)
        val redundantXSpace = viewWidth - (scale * drawableWidth)

        matrix.reset()
        matrix.setScale(scale, scale)
        matrix.postTranslate(redundantXSpace / 2f, redundantYSpace / 2f)
        
        imageMatrix = matrix
    }

    // Listener para Doble Toque
    private inner class DoubleTapListener : GestureDetector.SimpleOnGestureListener() {
        override fun onDoubleTap(e: MotionEvent): Boolean {
            // Al hacer doble toque, reseteamos el zoom a la normalidad
            fitImageToView()
            return true
        }
    }

    private inner class ScaleListener : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        override fun onScale(detector: ScaleGestureDetector): Boolean {
            var scaleFactor = detector.scaleFactor
            
            val values = FloatArray(9)
            matrix.getValues(values)
            val actualScale = values[Matrix.MSCALE_X]

            // Permitir reducir zoom más fácilmente
            if (actualScale * scaleFactor < 1f) {
                 // Si intenta hacerla más pequeña que el original, la forzamos al original
                 // Pero permitimos la reducción hasta llegar ahí
                 if (actualScale * scaleFactor < 0.9f) {
                    scaleFactor = 1f / actualScale
                 }
            } else if (actualScale * scaleFactor > 10f) {
                scaleFactor = 10f / actualScale
            }

            matrix.postScale(scaleFactor, scaleFactor, detector.focusX, detector.focusY)
            imageMatrix = matrix
            return true
        }
    }

    override fun onTouch(view: View, event: MotionEvent): Boolean {
        // Pasar el evento al detector de doble toque
        if (gestureDetector.onTouchEvent(event)) {
            return true
        }
        
        scaleDetector.onTouchEvent(event)
        val curr = PointF(event.x, event.y)

        val values = FloatArray(9)
        matrix.getValues(values)
        val scaleX = values[Matrix.MSCALE_X]

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                savedMatrix.set(matrix)
                start.set(curr)
                mode = DRAG
            }
            MotionEvent.ACTION_MOVE -> {
                if (mode == DRAG) {
                    // Solo permite mover si hay zoom (escala mayor a 1.01)
                    if (scaleX > 1.01f) {
                        val dx = curr.x - start.x
                        val dy = curr.y - start.y
                        matrix.set(savedMatrix)
                        matrix.postTranslate(dx, dy)
                        imageMatrix = matrix
                    }
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                mode = NONE
                // Si al soltar la imagen es más pequeña que el original, restaurar
                if (scaleX < 1f) {
                    fitImageToView()
                }
            }
        }
        
        // Necesario para detectar clicks y gestos
        if (mode == NONE) view.performClick()
        
        return true
    }
    
    override fun performClick(): Boolean {
        return super.performClick()
    }
}
