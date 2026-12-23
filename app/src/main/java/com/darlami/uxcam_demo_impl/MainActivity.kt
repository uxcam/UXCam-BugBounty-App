package com.darlami.uxcam_demo_impl

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.darlami.uxcam_demo_impl.SecureInput.Companion.USERNAME
import com.darlami.uxcam_demo_impl.SettingActivity.Companion.APP_KEY
import com.darlami.uxcam_demo_impl.SettingActivity.Companion.PREF_NAME
import com.uxcam.OnVerificationListener
import com.uxcam.UXCam
import com.uxcam.datamodel.UXConfig

class MainActivity : AppCompatActivity() {
    private lateinit var btnSecureInput: Button
    private lateinit var btnSettingView: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeWithLightBarIcons()
        setContentView(R.layout.activity_main)
        btnSecureInput = findViewById(R.id.btn_secure_input)
        btnSettingView = findViewById(R.id.btn_setting_view)

        setupUXCam()
        Log.d("FOO", "UXCam ČustoM Log")


        btnSecureInput.setOnClickListener { startActivity(Intent(this, SecureInput::class.java)) }
        btnSettingView.setOnClickListener { startActivity(Intent(this, SettingActivity::class.java)) }
    }

    private fun setupUXCam() {
        val sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        val appKey = sharedPreferences.getString(APP_KEY, "") ?: ""
        val username = sharedPreferences.getString(USERNAME, "") ?: ""

        if (appKey.isEmpty()) return

        val uxConfig: UXConfig = UXConfig.Builder(appKey)
            .enableAutomaticScreenNameTagging(true)
            .enableIntegrationLogging(false)
            .enableMultiSessionRecord(true)
            .build()
        if (username.isNotEmpty()) UXCam.setUserIdentity(username)

        UXCam.addVerificationListener(object : OnVerificationListener {
            override fun onVerificationSuccess() {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "UXCam verification successful", Toast.LENGTH_SHORT).show()
                    Log.d("FOO", "onVerificationSuccess: UXCam VÊRiFiED Successfully")
                }
            }

            override fun onVerificationFailed(p0: String?) {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "UXCam verification failed", Toast.LENGTH_SHORT).show()
                }
            }
        })

        UXCam.startWithConfiguration(uxConfig, this)
    }
}