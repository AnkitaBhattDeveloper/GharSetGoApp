package com.xcube.construction.xcubeLib.retrofit.dataModel

data class TransactionHistoryDataModel(
    val id: Int,
    val date: String,
    val m: List<TransactionHistoryDataMModel>
)

data class TransactionHistoryDataMModel(
    val id: Int,
    val name: String,
    val location: String,
    val time: String,
    val payment: String
)
