package com.example.loginapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecyclerActivity : AppCompatActivity() {

    private lateinit var recyclerUsuarios: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_recycler)

        recyclerUsuarios = findViewById(R.id.recyclerUsuarios)

        val usuarios = listOf(
            "Natalia",
            "Maria",
            "João",
            "Ana",
            "Pedro"
        )

        recyclerUsuarios.layoutManager = LinearLayoutManager(this)
        recyclerUsuarios.adapter = UsuarioAdapter(usuarios)
    }
}