package com.example.w03_lightmeup

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources

class MainActivity : AppCompatActivity() {

    // Tracks whether the light icon is currently "on"
    private var isLightOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Reference to the foreground icon that changes state
        val iconImageView = findViewById<ImageView>(R.id.iconImageView)

        // Set default icon when the app starts
        iconImageView.setImageDrawable(
            AppCompatResources.getDrawable(this, R.drawable.lightbulb_outline_24dp_e3e3e3)
        )

        // Tap: toggle between outline bulb and filled bulb
        iconImageView.setOnClickListener {
            if (isLightOn) {
                iconImageView.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.lightbulb_outline_24dp_e3e3e3)
                )
            } else {
                iconImageView.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.lightbulb_24dp_e3e3e3)
                )
            }

            // Flip state after each tap
            isLightOn = !isLightOn
        }

        // Long press: switch to torch icon
        iconImageView.setOnLongClickListener {
            iconImageView.setImageDrawable(
                AppCompatResources.getDrawable(this, R.drawable.flashlight_on_24dp_e3e3e3)
            )
            true
        }
    }
}