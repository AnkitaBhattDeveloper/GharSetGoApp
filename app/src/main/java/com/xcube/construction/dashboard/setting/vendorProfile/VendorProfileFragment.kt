package com.xcube.construction.dashboard.setting.vendorProfile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.xcube.construction.databinding.FragmentVendorProfileBinding
import com.xcube.construction.xcubeLib.adapter.VendorProfileAdapter
import com.xcube.construction.xcubeLib.retrofit.dataModel.VendorImageListDataModel

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class VendorProfileFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding: FragmentVendorProfileBinding
    private lateinit var recycler_view: RecyclerView
    private lateinit var iv_view_details: ImageView
    private lateinit var contactor_llyt: LinearLayout
    private var isExpanded = false
    private var isRotated = false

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
        binding = FragmentVendorProfileBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bootStrapInit()

    }


    private fun bootStrapInit() {
        initializeViews()
        initializeInputs()
        showImageList()

    }

    fun initializeViews() {
        binding.apply {
            recycler_view = recyclerView
            iv_view_details = ivViewDetails
            contactor_llyt = contactorLlyt

        }
      binding.incCustomToolbarLayout.tvToolbarHeading.text = "Profile"
    }

    fun initializeInputs() {

        iv_view_details.setOnClickListener {
            val rotationalAngle = if (isRotated) 0f else 180f
            iv_view_details.animate().rotation(rotationalAngle).setDuration(300).start()
            if (isExpanded) {
                contactor_llyt.visibility = View.GONE
            } else {
                contactor_llyt.visibility = View.VISIBLE
            }
            isRotated = !isRotated
            isExpanded = !isExpanded
        }
    }

    fun showImageList() {
        val newList = listOf(
            VendorImageListDataModel(1, "project_image 1", "https://picsum.photos/400/200"),
            VendorImageListDataModel(2, "project_image 2", "https://picsum.photos/400/201"),
            VendorImageListDataModel(3, "firstImage", "https://picsum.photos/400/202"),
            VendorImageListDataModel(4, "firstImage", "https://picsum.photos/400/203"),
            VendorImageListDataModel(5, "firstImage", "https://picsum.photos/400/204")
        )
        val vendorAdapter = VendorProfileAdapter(requireContext())
        recycler_view.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = vendorAdapter

        }
        vendorAdapter.submitList(newList)

    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            VendorProfileFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}