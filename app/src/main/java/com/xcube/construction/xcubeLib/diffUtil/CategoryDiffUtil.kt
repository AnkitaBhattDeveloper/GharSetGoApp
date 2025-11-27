package com.xcube.construction.xcubeLib.diffUtil

import androidx.recyclerview.widget.DiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.CategoryDataModel

class CategoryDiffUtil: DiffUtil.ItemCallback<CategoryDataModel>() {
    override fun areItemsTheSame(oldItem: CategoryDataModel, newItem: CategoryDataModel): Boolean {
     return oldItem.category_id == newItem.category_id
    }

    override fun areContentsTheSame(
        oldItem: CategoryDataModel,
        newItem: CategoryDataModel
    ): Boolean {
       return oldItem == newItem
    }
}