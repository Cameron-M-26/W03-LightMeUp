package com.example.w03_lightmeup

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources

class MainActivity : AppCompatActivity() {

    // Tracks which icon is currently showing
    // 0 = outline bulb, 1 = filled bulb, 2 = torch
    private var currentIconState = 0

    companion object {
        private const val TAG = "LightMeUp"
        private const val ICON_STATE_KEY = "icon_state_key"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d(TAG, "onCreate")

        val iconImageView = findViewById<ImageView>(R.id.iconImageView)

        // Restore previous icon state if available
        currentIconState = savedInstanceState?.getInt(ICON_STATE_KEY, 0) ?: 0
        Log.d(TAG, "Restored icon state: $currentIconState")

        // Display the correct icon when the app starts or is recreated
        updateIcon(iconImageView)

        // Tap: alternate between outline bulb and filled bulb
        iconImageView.setOnClickListener {
            currentIconState = when (currentIconState) {
                0 -> 1
                else -> 0
            }
            updateIcon(iconImageView)
        }

        // Long press: switch to torch icon
        iconImageView.setOnLongClickListener {
            currentIconState = 2
            updateIcon(iconImageView)
            true
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(ICON_STATE_KEY, currentIconState)
        Log.d(TAG, "onSaveInstanceState - icon state saved: $currentIconState")
    }

    private fun updateIcon(iconImageView: ImageView) {
        when (currentIconState) {
            0 -> {
                iconImageView.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.lightbulb_outline_24dp_e3e3e3)
                )
            }
            1 -> {
                iconImageView.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.lightbulb_24dp_e3e3e3)
                )
            }
            2 -> {
                iconImageView.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.flashlight_on_24dp_e3e3e3)
                )
            }
        }
    }
}