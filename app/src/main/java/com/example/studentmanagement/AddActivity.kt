/*
package com.example.studentmanagement

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.studentmanagement.R
import com.example.studentmanagement.databinding.ActivityAddBinding


class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    private lateinit var view:ProfileViewModel
    private var profileid =-1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        view = ViewModelProvider(this)[ProfileViewModel::class.java]

        profileid=intent.getIntExtra("id",-1)
        if(profileid!=-1){
            binding.nameEt.setText(intent.getStringExtra("name"))
            binding.deptEt.setText(intent.getStringExtra("dept"))
            binding.phoneEt.setText(intent.getStringExtra("phn"))
            binding.emailEt.setText(intent.getStringExtra("email"))
            binding.addressEt.setText(intent.getStringExtra("address"))
        }
        binding.saveBtn.setOnClickListener {
            val name = binding.nameEt.text.toString()
            val dept = binding.deptEt.text.toString()
            val email = binding.emailEt.text.toString()
            val phone = binding.phoneEt.text.toString()
            val address = binding.addressEt.text.toString()

                if (profileid==-1){
                    view.updateView(
                        Profile(id=profileid,name=name, email = email, department = dept, phone = phone, address = address)
                    )
                }
            else{
                view.insertView(
                    Profile(name=name, email = email, department = dept, phone = phone, address = address)
                )
                }
            Toast.makeText(this@AddActivity, "data saved successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}*/

package com.example.studentmanagement

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.studentmanagement.R
import com.example.studentmanagement.databinding.ActivityAddBinding


class AddActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddBinding
    private lateinit var viewModel: ProfileViewModel
    private var profileId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        profileId = intent.getIntExtra("id", -1)
        if (profileId != -1) {
            binding.nameEt.setText(intent.getStringExtra("name"))
            binding.deptEt.setText(intent.getStringExtra("dept"))
            binding.phoneEt.setText(intent.getStringExtra("phone"))
            binding.emailEt.setText(intent.getStringExtra("email"))
            binding.addressEt.setText(intent.getStringExtra("address"))
        }

        binding.saveBtn.setOnClickListener {
            val name = binding.nameEt.text.toString()
            val dept = binding.deptEt.text.toString()
            val email = binding.emailEt.text.toString()
            val phone = binding.phoneEt.text.toString()
            val address = binding.addressEt.text.toString()

            if (profileId == -1) {
                viewModel.insertView(
                    Profile(name = name, department = dept, phone = phone, email = email, address = address)
                )
            } else {
                viewModel.updateView(
                    Profile(id = profileId, name = name, department = dept, phone = phone, email = email, address = address)
                )
            }

            Toast.makeText(this, "Data saved successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
