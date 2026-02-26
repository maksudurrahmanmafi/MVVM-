package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import android.provider.Telephony.Mms.Intents
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.studentmanagement.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
//    private val imgpicker =registerForActivityResult(ActivityResultContracts.GetContent()){
//        uri ->
//        if(uri!=null){
//            binding.imgProfile.setImageURI(uri)
//        }
//    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        binding.imgCamera.setOnClickListener{
//            imgpicker.launch("image/*")
//        }

    binding.NextBtn.setOnClickListener{
        val name = binding.EdTxt.text.toString()
        
        if(name.isEmpty()){
            binding.EdTxt.error="Enter your Name"
            return@setOnClickListener
        }
        val intent = Intent(this,ProfileListActivity::class.java)
        intent.putExtra("username",name)
        startActivity(intent)
    }


    }
}