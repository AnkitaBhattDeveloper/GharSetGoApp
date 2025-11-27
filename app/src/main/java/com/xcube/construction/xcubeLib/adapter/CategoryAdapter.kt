package com.xcube.construction.xcubeLib.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.xcube.construction.databinding.CategoryLayoutBinding
import com.xcube.construction.xcubeLib.diffUtil.CategoryDiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.CategoryDataModel

class CategoryAdapter(context: Context):ListAdapter<CategoryDataModel,CategoryAdapter.ViewHolder>(CategoryDiffUtil()) {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = CategoryLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.onBind(getItem(position))
    }

    override fun getItemCount(): Int {
        return currentList.size
    }

    inner class ViewHolder(val binding:CategoryLayoutBinding):RecyclerView.ViewHolder(binding.root){

        fun onBind(item:CategoryDataModel){
            binding.categoryTitle.text = item.category_name
            binding.categoryImage.load(item.category_Image){
                crossfade(true)
            }

        }

    }


}