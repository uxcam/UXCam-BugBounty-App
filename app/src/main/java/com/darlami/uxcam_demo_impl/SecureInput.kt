package com.darlami.uxcam_demo_impl

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.darlami.uxcam_demo_impl.SettingActivity.Companion.APP_KEY
import com.darlami.uxcam_demo_impl.SettingActivity.Companion.PREF_NAME
import com.uxcam.UXCam

class SecureInput : AppCompatActivity() {
    private lateinit var btnSave: Button
    private lateinit var etUserName: EditText
    private lateinit var etAddress: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeWithLightBarIcons()
        setContentView(R.layout.activity_secure_input)
        btnSave = findViewById(R.id.btn_save)
        etUserName = findViewById(R.id.et_username)
        etAddress = findViewById(R.id.et_address)

        val sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        val userName = sharedPreferences.getString(USERNAME, "") ?: ""
        etUserName.setText(userName)

        UXCam.occludeSensitiveView(etAddress)

        btnSave.setOnClickListener {
            val enteredUserName = etUserName.text.toString()
            if (enteredUserName.isEmpty()) {
                etUserName.error = "Username can't be empty"
                return@setOnClickListener
            }
            sharedPreferences.edit().putString(USERNAME, enteredUserName).apply()
            Util.hideKeyboard(etUserName)
            etUserName.clearFocus()
            etAddress.clearFocus()
            Toast.makeText(this, "Username updated, need restart", Toast.LENGTH_SHORT).show()
        }

    }

    companion object {
        const val USERNAME = "username"
    }
}