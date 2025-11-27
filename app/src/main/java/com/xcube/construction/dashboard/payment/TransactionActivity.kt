package com.xcube.construction.dashboard.payment

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.xcube.construction.R
import com.xcube.construction.databinding.ActivityTransactionBinding
import com.xcube.construction.xcubeLib.adapter.TransactionHistoryAdapter
import com.xcube.construction.xcubeLib.components.BaseAPC
import com.xcube.construction.xcubeLib.retrofit.dataModel.TransactionHistoryDataMModel
import com.xcube.construction.xcubeLib.retrofit.dataModel.TransactionHistoryDataModel

class TransactionActivity : BaseAPC() {
    private lateinit var binding: ActivityTransactionBinding
    private lateinit var recycler_view: RecyclerView
    private lateinit var compose_view: ComposeView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTransactionBinding.inflate(layoutInflater)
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
        showList()
    }

    override fun initializeViews() {
        binding.apply {
            recycler_view = recyclerView
            compose_view = composeView
            incCustomToolbarLayout.tvToolbarHeading.text = "Transaction History"
        }
    }

    fun showList() {
        val dataList = listOf(
            TransactionHistoryDataMModel(1, "John Doe", "Maharastra,Mumbai", "9:45 am", "4,500"),
            TransactionHistoryDataMModel(2, "Cartel Dabral", "Gurgoan", "9:45 am", "4,500"),
            TransactionHistoryDataMModel(
                3,
                "Marcos Moraes",
                "Naya Gaon, Delhi",
                "9:45 am",
                "4,500"
            ),
            TransactionHistoryDataMModel(
                4,
                "Abhin Spire",
                "Sector-6,Chandigarh",
                "9:45 am",
                "4,500"
            ),
            TransactionHistoryDataMModel(5, "Maulana Farhan", "ISBT,Dehradun", "9:45 am", "4,500"),
            TransactionHistoryDataMModel(6, "Saransh Verma", ",Mumbai", "9:45 am", "4,500"),
            TransactionHistoryDataMModel(7, "Polina Doe", "Maharastra,Mumbai", "9:45 am", "4,500")
        )
        val newList = listOf(
            TransactionHistoryDataModel(1, "Friday, 25-04-2025", dataList),
            TransactionHistoryDataModel(2, "Saturday, 26-04-2025", dataList),
            TransactionHistoryDataModel(3, "Sunday, 27-04-2025", dataList),
            TransactionHistoryDataModel(4, "Monday, 28-04-2025", dataList),
        )

        compose_view.setContent {
            PreviewTransaction(context, newList)
        }

    }


    override fun initializeInputs() {
        TODO("Not yet implemented")
    }

    override fun initializeListeners() {
        TODO("Not yet implemented")
    }


}