package com.example.mbunisoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch 4 edittex and 1 button using ids
        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val password= findViewById<EditText>(R.id.password)
        val phone = findViewById<EditText>(R.id.phone)

        val signupbutton = findViewById<Button>(R.id.signup)

//        set onclick listener to the button

        signupbutton.setOnClickListener {
//            define  your api
            val api = "https://murayambuni.alwaysdata.net/api/signup"

//             create empty envelope to store user inputs
            val data = RequestParams()
//             put data inseide the envelope
            data.put("username", username.text.toString())
            data.put("email", email.text.toString())
            data.put("password", password.text.toString())
            data.put("phone", phone.text.toString())
//            define your helper object
            val helper = ApiHelper(applicationContext)
            helper.post(api, data)


        }
        val gotosignin = findViewById<TextView>(R.id.gotosignin)
        gotosignin.setOnClickListener {
            startActivity(Intent(this, SigninActivity::class.java))
        }


    }
}