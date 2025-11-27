package com.xcube.construction.dashboard.home

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.xcube.construction.R
import com.xcube.construction.dashboard.createProject.CreateProjectActivity
import com.xcube.construction.dashboard.projectDocuments.ProjectDocumentsActivity
import com.xcube.construction.dashboard.projectDocuments.ProjectImagesActivity
import com.xcube.construction.databinding.FragmentHomeBinding
import com.xcube.construction.xcubeLib.adapter.ApplyJobAdapter
import com.xcube.construction.xcubeLib.adapter.VendorProfileAdapter
import com.xcube.construction.xcubeLib.retrofit.dataModel.ApplyJobListDataModel
import com.xcube.construction.xcubeLib.retrofit.dataModel.VendorImageListDataModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class HomeFragment : Fragment() {

    private lateinit var _binding: FragmentHomeBinding
    private lateinit var pieChart: PieChart
    private lateinit var spinner: Spinner
    private lateinit var rv_apply_job: RecyclerView
    private lateinit var create_project_llyt: LinearLayout
    private lateinit var project_document_llyt: LinearLayout
    private lateinit var project_image_llyt: LinearLayout
    private lateinit var title_cp: TextView
    private lateinit var title_pd: TextView
    private lateinit var title_pi: TextView


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        return _binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bootStrapInit()
    }

    private fun bootStrapInit() {
        initializeViews()
        initializePieChart()
        initializeInputs()
        initializeTitle()
        showJobList()
    }

    private fun initializeViews() {
        _binding.incContentHomeFragment.apply {
            pieChart = progressPieChart
            rv_apply_job = rvApplyJob
            spinner = spinnerConstructionSite
            create_project_llyt = createProjectLlyt
            project_document_llyt = projectDocumentLlyt
            project_image_llyt = projectImageLlyt
            title_cp = titleCp
            title_pd = titlePd
            title_pi = titlePi

        }
    }

    fun initializeInputs() {
        initializeSpinner()
        create_project_llyt.setOnClickListener { view ->
            clickListener(view, CreateProjectActivity::class.java)
        }
        project_document_llyt.setOnClickListener { view ->
            clickListener(view, ProjectDocumentsActivity::class.java)
        }
        project_image_llyt.setOnClickListener { view ->
            clickListener(view, ProjectImagesActivity::class.java)
        }
    }

    private fun clickListener(view: View, targetedClass: Class<*>) {
        startActivity(Intent(requireContext(), targetedClass))


    }

    fun initializeTitle() {
        title_cp.text = getString(R.string.create_project)


    }


    private fun initializeSpinner() {
        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.construction_site_list,
            R.layout.spinner_item_layout
        )
        adapter.setDropDownViewResource(R.layout.spinner_item_layout)
        spinner.adapter = adapter
    }

    fun initializePieChart() {

        val green = ContextCompat.getColor(requireContext(), R.color.progress_complete)
        val grey = ContextCompat.getColor(requireContext(), R.color.progress_pending)

        val entries = ArrayList<PieEntry>()
        entries.add(PieEntry(75f)) // Completed
        entries.add(PieEntry(25f)) // Remaining


        val dataSet = PieDataSet(entries, "")
        dataSet.setDrawValues(false) // Hide slice labels
        dataSet.colors = listOf(green, grey)
        dataSet.sliceSpace = 3f


        val data = PieData(dataSet)
        pieChart.data = data

// Customization to make it look like a donut
        pieChart.isDrawHoleEnabled = true
        pieChart.setHoleColor(Color.WHITE)
        pieChart.setTransparentCircleAlpha(0)
        pieChart.holeRadius = 80f

        pieChart.setDrawEntryLabels(false)
        pieChart.description.isEnabled = false
        pieChart.legend.isEnabled = false
        pieChart.setUsePercentValues(false)

// Optional center text
        pieChart.centerText = "75%"
        pieChart.setCenterTextSize(12f)

        pieChart.animateY(1000)
        pieChart.invalidate()


    }

    private fun showJobList() {
        val newList = listOf(
            ApplyJobListDataModel(
                1,
                "Labour",
                "https://plus.unsplash.com/premium_photo-1681691912442-68c4179c530c?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                "400"
            ),
            ApplyJobListDataModel(
                2,
                "Contractor",
                "https://plus.unsplash.com/premium_photo-1681691912442-68c4179c530c?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                "800"
            ),
            ApplyJobListDataModel(
                3,
                "Carpenter",
                "https://plus.unsplash.com/premium_photo-1681691912442-68c4179c530c?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                "500"
            ),
            ApplyJobListDataModel(
                4,
                "Painter",
                "https://plus.unsplash.com/premium_photo-1681691912442-68c4179c530c?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                "780"
            ),
            ApplyJobListDataModel(
                5,
                "Labour",
                "https://plus.unsplash.com/premium_photo-1681691912442-68c4179c530c?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                "400"
            )
        )
        val jobAdapter = ApplyJobAdapter(requireContext())
        rv_apply_job.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = jobAdapter

        }
        jobAdapter.submitList(newList)
    }


    override fun onDestroyView() {
        super.onDestroyView()

    }

}