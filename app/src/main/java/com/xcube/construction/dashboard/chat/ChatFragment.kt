package com.xcube.construction.dashboard.chat

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.xcube.construction.R
import com.xcube.construction.databinding.FragmentChatBinding
import com.xcube.construction.xcubeLib.adapter.ChatAdapter
import com.xcube.construction.xcubeLib.retrofit.dataModel.ChatDataModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class ChatFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding: FragmentChatBinding
    private lateinit var rv_Message: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bootStrapInit()

    }

    private fun bootStrapInit() {
        initializeViews()
        showList()
    }

    private fun initializeViews() {
        binding.apply {
            rv_Message = rvMessage

        }
    }

    private fun showList() {
        val staticChatList = listOf(
            ChatDataModel(id = "1", message = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam,labore et dolore magna aliqua. Ut enim ad minim veniam,labore et dolore magna aliqua. Ut enim ad minim veniam,labore et dolore magna aliqua. Ut enim ad minim veniam,labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur.", senderId = "user_1"),
            ChatDataModel(id = "2", message = "Hello! How are you?", senderId = "user_2"),
            ChatDataModel(id = "3", message = "I'm good, thanks!", senderId = "user_1"),
            ChatDataModel(id = "4", message = "Great to hear that.", senderId = "user_2"),
            ChatDataModel(id = "5", message = "Can you please send me the link of the song", senderId = "user_1"),
            ChatDataModel(id = "6", message = "that you were listening yesterday at the bus station?", senderId = "user_1"),
            ChatDataModel(id = "7", message = "Ohh !! sure I'll send it to you, give me a second. ", senderId = "user_2"),
            ChatDataModel(id = "8", message = "yeah, I've sent it to you, please check it.", senderId = "user_2"),
            ChatDataModel(id = "9", message = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, Lorem ipsum dolor sit amet, consectetur adipiscing elit, Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur.", senderId = "user_2"),
            ChatDataModel(id = "10", message = "yeah, I've sent it to you, please check it.", senderId = "user_2")
        )

        val currentUserId = "user_1"
        val chatAdapter = ChatAdapter(currentUserId)
        rv_Message.layoutManager = LinearLayoutManager(requireContext())

        rv_Message.adapter = chatAdapter

// Set static data
        chatAdapter.submitList(staticChatList)


    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ChatFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}