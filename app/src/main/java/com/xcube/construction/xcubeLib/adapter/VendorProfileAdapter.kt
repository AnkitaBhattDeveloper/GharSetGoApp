package com.xcube.construction.xcubeLib.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import coil.load
import com.xcube.construction.databinding.VendorProfileLayoutBinding
import com.xcube.construction.xcubeLib.diffUtil.VendorProfileDiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.VendorImageListDataModel

class VendorProfileAdapter(val context: Context) :
    ListAdapter<VendorImageListDataModel, VendorProfileAdapter.ViewHolder>(VendorProfileDiffUtil()) {
    private val imageList = mutableListOf<VendorImageListDataModel>()


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            VendorProfileLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return currentList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.onBind(getItem(position))
    }


    inner class ViewHolder(val binding: VendorProfileLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(item: VendorImageListDataModel) {

            binding.ivReview.load(item.image_url) {
                crossfade(true)

            }


        }

    }

}
