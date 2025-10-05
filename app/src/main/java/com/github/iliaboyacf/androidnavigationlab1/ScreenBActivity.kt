package com.github.iliaboyacf.androidnavigationlab1

import android.content.Intent
import android.os.Bundle
import com.github.iliaboyacf.androidnavigationlab1.databinding.ActivityScreenBBinding

class ScreenBActivity : BaseActivity() {

    private lateinit var binding: ActivityScreenBBinding

    override fun onCreate(savedInstanceBundle: Bundle?) {
        super.onCreate(savedInstanceBundle)
        binding = ActivityScreenBBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        binding.btnNext.setOnClickListener {
            log("Button pressed - going to C")
            startActivity(Intent(this, ScreenCActivity::class.java))
        }
    }

}
