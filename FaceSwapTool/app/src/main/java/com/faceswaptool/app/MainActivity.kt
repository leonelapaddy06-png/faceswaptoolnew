package com.faceswaptool.app

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.graphics.Color

/**
 * FaceSwapTool — version 1.0.0
 *
 * A deliberately inactive application shell.
 * It displays a clean blank screen and does not access the camera,
 * photos, files, network, contacts, or user accounts.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )

        val surface = View(this).apply {
            setBackgroundColor(Color.WHITE)
            contentDescription = getString(R.string.app_name)
            isFocusable = false
            isClickable = false
        }
        setContentView(surface)
    }
}
