package com.example.kabaddicounterapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.kabaddicounterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    val viewModel: ScoreViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val binding: ActivityMainBinding= DataBindingUtil.setContentView(this,R.layout.activity_main)
        binding.viewmodelvar=viewModel
        binding.lifecycleOwner=this
        binding.Plus1A.setOnClickListener { view -> viewModel.incA1() }
        binding.Plus2A.setOnClickListener { view -> viewModel.incA2() }
        binding.Plus1B.setOnClickListener { view -> viewModel.incB1() }
        binding.Plus2B.setOnClickListener { view -> viewModel.incB2() }
        binding.Reset.setOnClickListener { view -> viewModel.reset() }
    }
}