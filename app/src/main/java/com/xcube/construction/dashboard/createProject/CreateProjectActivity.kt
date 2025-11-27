package com.xcube.construction.dashboard.createProject

import android.content.Context
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.datepicker.MaterialDatePicker
import com.xcube.construction.R
import com.xcube.construction.databinding.ActivityCreateProjectBinding
import com.xcube.construction.xcubeLib.components.BaseAPC
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CreateProjectActivity : BaseAPC() {
    private lateinit var binding: ActivityCreateProjectBinding
    private lateinit var tv_startDate: TextView
    private lateinit var tv_dueDate: TextView
    private lateinit var compose_view: ComposeView
    private lateinit var contact_compose_view: ComposeView

    //  private lateinit var et_address: EditText
    lateinit var materialDatePicker: MaterialDatePicker<Long>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCreateProjectBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        bootStrapInit()
    }

    override val context: Context
        get() = this

    override fun bootStrapInit() {
        initializeViews()
        initializeInputs()
        initializeDatePicker()
        initializeListeners()
    }


    override fun initializeViews() {
        binding.apply {
            incCustomToolbarLayout.tvToolbarHeading.apply {
                text = "Add New Project"
                textSize = 20f
            }
            tv_startDate = tvStartDate
            tv_dueDate = tvDueDate
            compose_view = composeView
            contact_compose_view = contactComposeView


        }
    }

    override fun initializeInputs() {
        compose_view.setContent {
            AddressFormPreview()
        }
        contact_compose_view.setContent {
            ContactFormPreview()
        }

    }


    override fun initializeListeners() {
        tv_startDate.setOnClickListener {
            setDatePicker(tv_startDate)
        }
        tv_dueDate.setOnClickListener {
            setDatePicker(tv_dueDate)
        }
    }


    private fun initializeDatePicker() {
        val builder = MaterialDatePicker.Builder.datePicker()
        builder.apply {
            setTitleText("Select Date")
            setPositiveButtonText("Confirm")
            setNegativeButtonText("Cancel")
            setSelection(MaterialDatePicker.todayInUtcMilliseconds())
        }
        materialDatePicker = builder.build()
    }


    private fun setDatePicker(tvDate: TextView) {
        materialDatePicker.show(supportFragmentManager, "DATE PICKER")
        materialDatePicker.addOnPositiveButtonClickListener { selection ->
            val selectedDate =
                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(selection))
            tvDate.text = selectedDate

        }

    }




}