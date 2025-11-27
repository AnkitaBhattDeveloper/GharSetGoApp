package com.xcube.construction.xcubeLib.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.xcube.construction.databinding.TransactionLayoutBinding
import com.xcube.construction.xcubeLib.diffUtil.TransactionHistoryDiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.TransactionHistoryDataModel

class TransactionHistoryAdapter(context: Context):ListAdapter<TransactionHistoryDataModel,TransactionHistoryAdapter.ViewHolder>(TransactionHistoryDiffUtil()) {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = TransactionLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.onBind(item = getItem(position))
    }

    inner class ViewHolder(val binding:TransactionLayoutBinding):RecyclerView.ViewHolder(binding.root){
        fun onBind(item:TransactionHistoryDataModel){

        }
    }

}