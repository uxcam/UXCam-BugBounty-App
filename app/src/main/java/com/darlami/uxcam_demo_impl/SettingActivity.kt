package com.darlami.uxcam_demo_impl

import android.content.Context
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.internal.ViewUtils.hideKeyboard

class SettingActivity : AppCompatActivity() {
    private lateinit var etAppKey: EditText
    private lateinit var btnApply: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeWithLightBarIcons()
        setContentView(R.layout.activity_setting)
        etAppKey = findViewById(R.id.et_app_key)
        btnApply = findViewById(R.id.btn_apply)

        val sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        val appKey = sharedPreferences.getString(APP_KEY, "") ?: ""
        etAppKey.setText(appKey)

        btnApply.setOnClickListener {
            val enteredAppKey = etAppKey.text.toString()
            if (enteredAppKey.isEmpty()) {
                etAppKey.error = "App key can't be empty"
                return@setOnClickListener
            }
            etAppKey.clearFocus()
            Util.hideKeyboard(etAppKey)
            sharedPreferences.edit().putString(APP_KEY, enteredAppKey).apply()
            Toast.makeText(this, "AppId updated, need restart", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        const val APP_KEY = "app_key"
        const val PREF_NAME = "setting"
    }
}
