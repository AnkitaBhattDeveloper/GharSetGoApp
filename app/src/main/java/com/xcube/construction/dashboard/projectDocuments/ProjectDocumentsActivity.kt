package com.xcube.construction.dashboard.projectDocuments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xcube.construction.R
import com.xcube.construction.databinding.ActivityCreateProjectBinding
import com.xcube.construction.databinding.ActivityProjectDocumentsBinding
import com.xcube.construction.xcubeLib.components.BaseAPC

class ProjectDocumentsActivity : BaseAPC() {
    private lateinit var binding: ActivityProjectDocumentsBinding
    private lateinit var compose_view: ComposeView
    private lateinit var spinner: Spinner
    private lateinit var tv_selected_name: TextView
    override val context: Context
        get() = this

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProjectDocumentsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        bootStrapInit()

    }

    override fun bootStrapInit() {
        initializeViews()
        initializeInputs()
        initializeSpinner()
        getSpinnerValue()
    }

    override fun initializeViews() {
        binding.apply {
            compose_view = composeView
            incCustomToolbarLayout.tvToolbarHeading.text = "Documents"
            spinner = spinnerConstructionSite
            tv_selected_name = tvSpinnerProjectName
        }
    }


    override fun initializeInputs() {
        compose_view.setContent {
           PreviewProjectDocumentUI()
        }
    }
    private fun initializeSpinner(){
        val adapter = ArrayAdapter.createFromResource(this,R.array.construction_site_list,R.layout.spinner_item_layout)
        adapter.setDropDownViewResource(R.layout.spinner_item_layout)
        spinner.adapter = adapter

    }

    private fun getSpinnerValue(){
        spinner.onItemSelectedListener =  object: AdapterView.OnItemSelectedListener {


            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItem = parent?.getItemAtPosition(position).toString()
                Log.e("TAG", "onItemSelected:value of selectedItme --- $selectedItem position =-- $position ", )
                tv_selected_name.text = if (selectedItem.isNullOrEmpty() || position == 0) "All Documents" else "All Documents of $selectedItem"

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }



        }
    }


    override fun initializeListeners() {
        TODO("Not yet implemented")
    }



}