package com.xcube.construction.xcubeLib.diffUtil

import androidx.recyclerview.widget.DiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.VendorImageListDataModel

class VendorProfileDiffUtil : DiffUtil.ItemCallback<VendorImageListDataModel>() {
    override fun areItemsTheSame(
        oldItem: VendorImageListDataModel,
        newItem: VendorImageListDataModel
    ): Boolean {
        return oldItem.image_id == newItem.image_id
    }

    override fun areContentsTheSame(
        oldItem: VendorImageListDataModel,
        newItem: VendorImageListDataModel
    ): Boolean {
       return oldItem == newItem
    }
}