package com.xcube.construction.dashboard.setting.vendorProfile

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.xcube.construction.R
import com.xcube.construction.databinding.FragmentEditProfileBinding
import com.xcube.construction.xcubeLib.retrofit.viewModel.ProfileViewModel

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class EditProfile : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding: FragmentEditProfileBinding
    private lateinit var compose_view: ComposeView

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
        binding = FragmentEditProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bootStrapInit()
    }

    private fun bootStrapInit() {
        initializeViews()
    }

    private fun initializeViews() {
        binding.apply {
            compose_view = composeView
            incCustomToolbarLayout.tvToolbarHeading.text = "Edit Profile"
        }
        compose_view.setContent {
            val profileViewModel: ProfileViewModel = viewModel(LocalViewModelStoreOwner.current!!)
            PreviewEditProfile(requireContext(), profileViewModel)
        }
    }

    companion object {
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            EditProfile().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}