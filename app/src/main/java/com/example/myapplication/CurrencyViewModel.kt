package com.example.myapplication
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CurrencyViewModel :ViewModel(){
    private val _dolares= MutableLiveData("ingrese un monto")
    val dolares: LiveData<String>get() = _dolares

    fun convertir(soles: Double){
        val tasa=3.75
        val resultado = soles/tasa
        _dolares.value="equivale a :$${String.format("%.2f",resultado)}USD"

    }
}