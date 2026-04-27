package com.example.mbunisoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the necessary by their ids
        val product_name = findViewById<TextView>(R.id.product_name)
        val product_cost = findViewById<TextView>(R.id.product_cost)
        val product_photo = findViewById<ImageView>(R.id.product_photo)
        val phone = findViewById<EditText>(R.id.phone)
        val paybutton = findViewById<Button>(R.id.pay)
        val product_descritpion = findViewById<TextView>(R.id.product_description)

//        recieve product deatails coming from the main activity
        val productname = intent.getStringExtra("product_name")
        val productphoto = intent.getStringExtra("product_photo")
        val productdescription = intent.getStringExtra("product_description")
        val productcost = intent.getIntExtra("product_cost", 0)
//        assing the textview real data
        product_name.text = productname
        product_cost.text = "Ksh  $productcost"
//        we will put the image later
        val imageUrl = "https://murayambuni.alwaysdata.net/static/images/${productphoto}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(product_photo)




//        set onclick listner to the button
        paybutton.setOnClickListener {
//            define your mpesa api
            val api = "https://murayambuni.alwaysdata.net/api/mpesa_payment"

//            define empty envelope
            val data = RequestParams()
            data.put("phone", phone.text.toString())
            data.put("amount", productcost)
//             define your helper and post data
            val helper = ApiHelper(applicationContext)
            helper.post(api,data)
        }

    }
}