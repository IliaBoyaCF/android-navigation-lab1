package com.github.iliaboyacf.androidnavigationlab1

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    protected fun log(message: String) {
        Log.i("NAVIGATION", "${this::class.java.simpleName}: $message")
    }

    override fun onCreate(savedInstanceBundle: Bundle?) {
        super.onCreate(savedInstanceBundle)
        log("onCreate")
    }

    override fun onResume() {
        super.onResume()
        log("onResume")
    }

    override fun onStart() {
        super.onStart()
        log("onStart")
    }


}