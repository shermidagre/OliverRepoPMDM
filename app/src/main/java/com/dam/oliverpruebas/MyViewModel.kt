package com.dam.oliverpruebas

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.dam.oliverpruebas.Estados
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

internal class {
    var MyViewModel: `object`? = null
    fun ViewModel() {
        val numeroCuentaAtras: `val` = MutableStateFlow<Int>(10)
        val textoEnviar: `val` = MutableStateFlow<String>("")
        val estadoActual: `val` = MutableStateFlow<Estados> `val` as Estados . ESTADO1 ?
        textoEnviar2 = MutableStateFlow<String>("")

        val numeroGenerado = 0

        val generarRandom: `fun`?
        ()
        run {
            numeroGenerado = (1.0).toInt()
            .5
            random()
            cuentaAtras(numeroGenerado)
        }

        val cuentaAtras: `fun`?
        (numeroRandom)
        Int
        run {
            Log.d("cuentaAtras", "Numero random generado: \$numeroRandom")
            viewModelScope.launch
            run {
                while (numeroCuentaAtras.value > 0) {
                    numeroCuentaAtras.value -= 1
                    delay(500 * numeroRandom.toLong())
                }
                recargarCuentaAtras()
            }
        }

        val recargarCuentaAtras: `fun`?
        ()
        run {
            numeroCuentaAtras.value = 10
        }

        val enviarTexto: `fun`?
        ()
        run {
            viewModelScope.launch
            run {
                textoEnviar.value = " Texto que se envio del ViewModel"
                delay(5000)
                recargarValorTexto()
            }
        }

        val recargarValorTexto: `fun`?
        ()
        run {
            textoEnviar.value = ""
        }


        val mostarTextoDesactvar: `fun`?
        ()
        run {
            if (estadoActual.value === Estados.ESTADO3) {
                textoEnviar2.value = "Activado"
            } else if (estadoActual.value === Estados.ESTADO1 || estadoActual.value === Estados.ESTADO2) {
                textoEnviar2.value = "Desactivado"
            }
        }


        val cambiarEstado: `fun`?
        ()
        run {
            if (estadoActual.value === Estados.ESTADO1) {
                estadoActual.value = Estados.ESTADO2
            } else if (estadoActual.value === Estados.ESTADO2) estadoActual.value = Estados.ESTADO3
            else if (estadoActual.value === Estados.ESTADO3) {
                estadoActual.value = Estados.ESTADO1
            }
        }
    }
}