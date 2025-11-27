package com.xcube.construction.xcubeLib.diffUtil

import androidx.recyclerview.widget.DiffUtil
import com.xcube.construction.xcubeLib.retrofit.dataModel.ApplyJobListDataModel

class ApplyJobDiffUtil:DiffUtil.ItemCallback<ApplyJobListDataModel>() {
    override fun areItemsTheSame(
        oldItem: ApplyJobListDataModel,
        newItem: ApplyJobListDataModel
    ): Boolean = oldItem.jobId == newItem.jobId

    override fun areContentsTheSame(
        oldItem: ApplyJobListDataModel,
        newItem: ApplyJobListDataModel
    ): Boolean = oldItem == newItem
}