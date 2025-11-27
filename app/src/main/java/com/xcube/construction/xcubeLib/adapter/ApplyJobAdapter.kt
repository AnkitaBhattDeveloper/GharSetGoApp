package com.xcube.construction.xcubeLib.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.xcube.construction.dashboard.job.JobDetailActivity
import com.xcube.construction.databinding.ApplyJobLayoutBinding
import com.xcube.construction.xcubeLib.diffUtil.ApplyJobDiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.ApplyJobListDataModel

class ApplyJobAdapter(val context: Context):
    ListAdapter<ApplyJobListDataModel, ApplyJobAdapter.ViewHolder>(ApplyJobDiffUtil()){


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
       val binding = ApplyJobLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.onBind(getItem(position))
    }


    inner class ViewHolder(val binding:ApplyJobLayoutBinding):RecyclerView.ViewHolder(binding.root){

        fun onBind(item:ApplyJobListDataModel){
            binding.jobTitle.text = item.jobTitle
            binding.jobPay.text ="₹${item.pay}"
            binding.jobImage.load(item.jobImage){
                crossfade(true)
            }
            binding.view.setOnClickListener{
                context.startActivity(Intent(context,JobDetailActivity::class.java))
            }

        }

    }





}