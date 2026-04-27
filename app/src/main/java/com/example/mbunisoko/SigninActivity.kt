package com.example.mbunisoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find the two edittext and one button by use of their ids
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signinbtn = findViewById<Button>(R.id.signin)

//        specify the url endpoint
        signinbtn.setOnClickListener {
            val api = "https://murayambuni.alwaysdata.net/api/signin"
//            create a requestparams that will take your two inputs as a bundle
            val data = RequestParams()

            // insert the two details in form of key-value pairs
            data.put("email", email.text.toString())
            data.put("password", password.text.toString())

            // import the helper class
            val helper = ApiHelper(application)

            // access the function post_login inside of the helper class
            helper.post_login(api, data)



        }
        val gotosignup = findViewById<TextView>(R.id.gotosignup)
        gotosignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }


    }
}