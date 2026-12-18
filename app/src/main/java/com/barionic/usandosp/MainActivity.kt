package com.barionic.usandosp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private var ligado = false
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        imageView = findViewById(R.id.imageView)

        sharedPreferences = getSharedPreferences("MeuApp", MODE_PRIVATE)

        ligado= sharedPreferences.getBoolean("ligado", false) //iniciar chave
        if (ligado){
            imageView.setImageResource(android.R.drawable.star_big_on)
        } else{
            imageView.setImageResource(android.R.drawable.star_big_off)
        }

    }

    fun btOnOffClick(view: View) {
        when(ligado) {
            true -> {
                ligado = false
                imageView.setImageResource(android.R.drawable.star_big_off)
            }
            false -> {
                ligado = true
                imageView.setImageResource(android.R.drawable.star_big_on)
            }
        }

        val editor = sharedPreferences.edit()
        editor.putBoolean("ligado", ligado)
        editor.apply()

    }

    fun btConfiguracoesOnClick(view: View) {
        val intent = Intent(this, SettingsActivity::class.java)
        startActivity(intent)
    }

}