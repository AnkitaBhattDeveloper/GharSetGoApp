package com.xcube.construction.dashboard.category

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.xcube.construction.R
import com.xcube.construction.databinding.FragmentCategoryBinding
import com.xcube.construction.xcubeLib.adapter.CategoryAdapter
import com.xcube.construction.xcubeLib.retrofit.dataModel.CategoryDataModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class CategoryFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var binding: FragmentCategoryBinding
    private lateinit var rv_category: RecyclerView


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
        binding = FragmentCategoryBinding.inflate(inflater, container, false)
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
            rv_category = rvCategory
            incCustomToolbarLayout.tvToolbarHeading.text = "Category"
        }


    }

    fun showList() {
        val newList = listOf(
            CategoryDataModel(1, "Workers", R.drawable.labour),
            CategoryDataModel(2, "Carpenters", R.drawable.carpenter),
            CategoryDataModel(3, "Electricians", R.drawable.electrician),
            CategoryDataModel(4, "Plumbers", R.drawable.plumber),
            CategoryDataModel(5, "Painters", R.drawable.painter),
            CategoryDataModel(6, "Welders", R.drawable.welder),
            CategoryDataModel(7, "Machine Operator", R.drawable.crane),
            CategoryDataModel(8, "Safety Officers", R.drawable.safety_officer),
            CategoryDataModel(9, "Contractors", R.drawable.contractor),
            CategoryDataModel(10, "Clients", R.drawable.client),
        )
        val category_adapter = CategoryAdapter(requireContext())
        rv_category.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = category_adapter
        }
        category_adapter.submitList(newList)

    }


    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CategoryFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}