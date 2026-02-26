/*
package com.example.studentmanagement

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.example.studentmanagement.databinding.ProfileListBinding


class ProfileAdapter(private val list:List<Profile>,
    private val onUpdate:(Profile)->Unit,
    private val onDelete:(Profile)->Unit
):RecyclerView.Adapter<ProfileAdapter.viewHolder>() {
    inner  class viewHolder(val binding: ProfileListBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
       val montu =ProfileListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return viewHolder(montu)
    }



    override fun onBindViewHolder(holder: viewHolder, position: Int) {
       val profile = list[position]
//        holder.binding.ImgView.setImageResource(profile.image)
        holder.binding.nameTv.text=profile.name
        holder.binding.PhoneTv.text=profile.phone
        holder.binding.EmailTv.text=profile.email
        holder.binding.AddressTv.text=profile.address
        holder.binding.upBtn.setOnClickListener{
            onUpdate(profile)
        }
        holder.binding.delBtn.setOnClickListener {
            onDelete(profile)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}*/

package com.example.studentmanagement

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.studentmanagement.databinding.ProfileListBinding


class ProfileAdapter(
    private val list: List<Profile>,
    private val onUpdate: (Profile) -> Unit,
    private val onDelete: (Profile) -> Unit
) : RecyclerView.Adapter<ProfileAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ProfileListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ProfileListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val profile = list[position]
        holder.binding.nameTv.text = profile.name
        holder.binding.PhoneTv.text = profile.phone
        holder.binding.EmailTv.text = profile.email
        holder.binding.AddressTv.text = profile.address

        holder.binding.upBtn.setOnClickListener { onUpdate(profile) }
        holder.binding.delBtn.setOnClickListener { onDelete(profile) }
    }

    override fun getItemCount(): Int = list.size
}

