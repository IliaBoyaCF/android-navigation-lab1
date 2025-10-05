package com.github.iliaboyacf.androidnavigationlab1

import android.content.Intent
import android.os.Bundle
import com.github.iliaboyacf.androidnavigationlab1.databinding.ActivityScreenABinding

class ScreenAActivity : BaseActivity() {

    private lateinit var binding: ActivityScreenABinding

    override fun onCreate(savedInstanceBundle: Bundle?) {
        super.onCreate(savedInstanceBundle)
        binding = ActivityScreenABinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        binding.btnNext.setOnClickListener {
            log("Button has been pressed - going to screen B")
            startActivity(Intent(this, ScreenBActivity::class.java))
        }
    }

}