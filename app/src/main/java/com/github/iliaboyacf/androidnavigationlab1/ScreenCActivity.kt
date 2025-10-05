package com.github.iliaboyacf.androidnavigationlab1

import android.content.Intent
import android.os.Bundle
import com.github.iliaboyacf.androidnavigationlab1.databinding.ActivityScreenCBinding

class ScreenCActivity : BaseActivity() {

    private lateinit var binding: ActivityScreenCBinding

    override fun onCreate(savedInstanceBundle: Bundle?) {
        super.onCreate(savedInstanceBundle)
        binding = ActivityScreenCBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        binding.btnNext.setOnClickListener {
            log("Button pressed - going to A and clearing stack")
            startActivity(Intent(this, ScreenAActivity::class.java))
        }
    }

}