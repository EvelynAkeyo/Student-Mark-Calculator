package com.example.studentmarkcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat




class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtName = findViewById<EditText>(R.id.edtName)
        val test1 = findViewById<EditText>(R.id.edtNum1)
        val test2 = findViewById<EditText>(R.id.EditNum2)
        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val calculate = findViewById<Button>(R.id.btnCalculate)
        val clear = findViewById<Button>(R.id.btnClear)


        calculate.setOnClickListener()
        {

            val name = edtName.text.toString()
            val t1 = test1.text.toString().toInt()
            val t2 = test2.text.toString().toInt()

            val obj = Student(name, t1, t2)
            txtDisplay.text = obj.calcFinalMark().toString()
        }

        clear.setOnClickListener()
        {

            edtName.setText(" ")
            test1.setText(" ")
            test2.setText(" ")
            txtDisplay.setText(" ")

        }

















        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnCalculate)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}