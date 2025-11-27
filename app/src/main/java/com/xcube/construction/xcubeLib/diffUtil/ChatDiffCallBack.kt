package com.xcube.construction.xcubeLib.diffUtil

import androidx.recyclerview.widget.DiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.ChatDataModel

class ChatDiffCallback : DiffUtil.ItemCallback<ChatDataModel>() {
    override fun areItemsTheSame(oldItem: ChatDataModel, newItem: ChatDataModel): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: ChatDataModel, newItem: ChatDataModel): Boolean {
        return oldItem == newItem
    }
}
