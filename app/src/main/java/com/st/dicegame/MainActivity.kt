package com.st.dicegame

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val image1: ImageView = findViewById(R.id.dice_1)

        val image2: ImageView = findViewById(R.id.dice_2)


        val btn: Button = findViewById(R.id.roll_btn)

        btn.setOnClickListener {
            val randomNo1 = (1..6).random()
            val randomNo2 = (1..6).random()
            val pic1 = when(randomNo1){
                1-> R.drawable.dice_1
                2-> R.drawable.dice_2
                3-> R.drawable.dice_3
                4-> R.drawable.dice_4
                5-> R.drawable.dice_5
                else-> R.drawable.dice_6
            }
            val pic2 = when(randomNo2){
                1-> R.drawable.dice_1
                2-> R.drawable.dice_2
                3-> R.drawable.dice_3
                4-> R.drawable.dice_4
                5-> R.drawable.dice_5
                else-> R.drawable.dice_6
            }
            if (randomNo1>randomNo2)
                Toast.makeText(this, "Player 1 wins!", Toast.LENGTH_SHORT).show()
            else if (randomNo1<randomNo2)
                Toast.makeText(this, "Player 2 wins!", Toast.LENGTH_SHORT).show()
            else
                Toast.makeText(this, "Draw!", Toast.LENGTH_SHORT).show()

            image1.setImageResource(pic1)
            image2.setImageResource(pic2)

        }
    }
}