/*
package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.studentmanagement.R
import com.example.studentmanagement.databinding.ActivityProfileListBinding


class ProfileListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileListBinding
    private lateinit var viewModel: ProfileViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.fabAdd.setOnClickListener{
            startActivity(Intent(this,AddActivity::class.java))
        }
        binding.recview.layoutManager=LinearLayoutManager(this)
        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]
        viewModel.profileLiveData.observe(this){
            list->
            binding.CntTv.text = "Total count: ${list.size}"

            val adapter = ProfileAdapter<Any>(
                list,
                onUpdate = {profile ->
                    val intent=Intent(this,AddActivity::class.java)
                    intent.putExtra("name",profile.name)
                    intent.putExtra("dept",profile.department)
                    intent.putExtra("email",profile.email)
                    intent.putExtra("phone",profile.phone)
                    intent.putExtra("address",profile.address)

                },
                onDelete = {
                        profile ->
                    val builder =androidx.appcompat.app.AlertDialog.Builder(this)
                    builder.setTitle("Delete Note")
                    builder.setMessage("Are you sure you want to  delete the note ")
                    builder.setPositiveButton("Yes"){ _, _->
                        viewModel.deleteView(profile)


                    }
                    builder.setNegativeButton("No"){dialog,_ ->
                        dialog.dismiss()

                    }
                    builder.show()
                }
            )
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadProfile()
    }
}*/

package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.studentmanagement.R
import com.example.studentmanagement.databinding.ActivityProfileListBinding

class ProfileListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileListBinding
    private lateinit var viewModel: ProfileViewModel



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val user = intent.getStringExtra("username")
        binding.userTV.setText("Hello $user")

        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }

        binding.recview.layoutManager = LinearLayoutManager(this)

        viewModel.profileLiveData.observe(this) { list ->
            binding.CntTv.text = "Total count: ${list.size}"
            binding.recview.adapter = ProfileAdapter(list,
                onUpdate = { profile ->
                    val intent = Intent(this, AddActivity::class.java)
                    intent.putExtra("id", profile.id)
                    intent.putExtra("name", profile.name)
                    intent.putExtra("dept", profile.department)
                    intent.putExtra("phone", profile.phone)
                    intent.putExtra("email", profile.email)
                    intent.putExtra("address", profile.address)
                    startActivity(intent)
                },
                onDelete = { profile ->
                    val builder = androidx.appcompat.app.AlertDialog.Builder(this)
                    builder.setTitle("Delete Profile")
                    builder.setMessage("Are you sure you want to delete this profile?")
                    builder.setPositiveButton("Yes") { _, _ ->
                        viewModel.deleteView(profile)
                    }
                    builder.setNegativeButton("No") { dialog, _ -> dialog.dismiss() }
                    builder.show()
                })
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadProfile()
    }
}
