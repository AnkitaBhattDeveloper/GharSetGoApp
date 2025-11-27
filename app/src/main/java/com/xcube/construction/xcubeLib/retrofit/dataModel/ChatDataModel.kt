package com.xcube.construction.xcubeLib.retrofit.dataModel

data class ChatDataModel(
    val id: String,
    val message: String,
    val senderId: String,
    val messageType: MessageType = MessageType.TEXT
)

enum class MessageType {
    TEXT, IMAGE, FILE
}

