package com.example.notas.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong

class NotaViewModel : ViewModel () {

    private val _notas = MutableStateFlow<List<Nota>>(emptyList())
    val notas: StateFlow<List<Nota>> = _notas

    private val seq = AtomicLong(0)

    fun addNota(text: String) {
        val t = text.trim()
        if (t.isEmpty()) return
        val newNota = Nota(id = seq.incrementAndGet(), text = t)
        _notas.update { it + newNota }
    }


    fun removeNota(id: Long){
        _notas.update { list -> list.filterNot { it.id == id } }
    }
}

