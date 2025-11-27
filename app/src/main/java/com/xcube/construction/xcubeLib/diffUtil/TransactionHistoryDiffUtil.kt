package com.xcube.construction.xcubeLib.diffUtil

import androidx.recyclerview.widget.DiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.TransactionHistoryDataModel

class TransactionHistoryDiffUtil: DiffUtil.ItemCallback<TransactionHistoryDataModel>() {
    override fun areItemsTheSame(
        oldItem: TransactionHistoryDataModel,
        newItem: TransactionHistoryDataModel
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: TransactionHistoryDataModel,
        newItem: TransactionHistoryDataModel
    ): Boolean {
       return oldItem == newItem
    }
}