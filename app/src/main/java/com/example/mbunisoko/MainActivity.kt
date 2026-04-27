package com.example.mbunisoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        fetch the signin and signup buttons usind ids
        val signupbutton = findViewById<Button>(R.id.signup)
        val siginbutton = findViewById<Button>(R.id.signin)
        val aboutbtn = findViewById<Button>(R.id.about)
        val speechtoText = findViewById<Button>(R.id.speachtotext)

        speechtoText.setOnClickListener {
            val intent = Intent(applicationContext, SpeachToTextActivity::class.java)
            startActivity(intent)
        }


        aboutbtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }

        signupbutton.setOnClickListener {
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }

        siginbutton.setOnClickListener {
            val intent = Intent(this, SigninActivity:: class.java)
            startActivity(intent)
        }
//        fetch progress bar and recyclerview
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

//         define your api
        val api = "https://murayambuni.alwaysdata.net/api/getproducts"

//        define helper and load  products
        val helper = ApiHelper(applicationContext)

        helper.loadProducts(api, recyclerview, progressbar )


        }
    }
