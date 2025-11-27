package com.xcube.construction.dashboard.setting

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.xcube.construction.R
import com.xcube.construction.dashboard.payment.TransactionActivity
import com.xcube.construction.databinding.FragmentSettingBinding


// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class SettingFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding :FragmentSettingBinding
    private lateinit var tv_profile :TextView
    private lateinit var tv_language :TextView
    private lateinit var tv_payments :TextView
    private lateinit var iv_view_profile :ImageView
    private lateinit var tv_contact_us :TextView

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
        binding = FragmentSettingBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bootStrapInit()
    }

    private fun bootStrapInit(){
        initializeViews()
        initializeListener()
    }

    fun initializeViews(){
        binding.apply {
            incCustomToolbarLayout.tvToolbarHeading.text = "Setting"
            tv_profile = tvProfile
            tv_language = tvLanguage
            tv_payments = tvPayments
            iv_view_profile = ivViewProfile
            tv_contact_us = tvContactUs
        }
    }

    fun initializeListener(){
        iv_view_profile.setOnClickListener{
            findNavController().navigate(R.id.action_setting_fragment_to_navigation_profile)
        }
        tv_language.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_setting_to_navigation_language)
        }
        tv_payments.setOnClickListener{
            startActivity(Intent(requireContext(),TransactionActivity::class.java))
        }
        tv_profile.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_setting_to_navigation_edit_profile)
        }
        tv_contact_us.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_setting_to_navigation_contact_us)
        }
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SettingFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}