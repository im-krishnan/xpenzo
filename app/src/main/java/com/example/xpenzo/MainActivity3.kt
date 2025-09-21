package com.example.xpenzo

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity3 : AppCompatActivity() {

    private val PREFS_NAME = "login_prefs"
    private val KEY_REMEMBER = "remember"
    private val KEY_USERNAME = "username"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        val usernameEditText = findViewById<EditText>(R.id.txtusername)
        val passwordEditText = findViewById<EditText>(R.id.txtpassword)
        val rememberMeCheckBox = findViewById<CheckBox>(R.id.checkBox)
        val loginButton = findViewById<Button>(R.id.btnlogin)
        val showPasswordCheckBox = findViewById<CheckBox>(R.id.checkShowPassword)

        // See/hide password functionality
        showPasswordCheckBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                passwordEditText.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                passwordEditText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            // Move cursor to the end after inputType change
            passwordEditText.setSelection(passwordEditText.text.length)
        }

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val isRemembered = prefs.getBoolean(KEY_REMEMBER, false)
        rememberMeCheckBox.isChecked = isRemembered
        if (isRemembered) {
            usernameEditText.setText(prefs.getString(KEY_USERNAME, ""))
        }

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()
            val rememberMe = rememberMeCheckBox.isChecked

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show()
            } else if (password.length < 8) {
                Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show()
            } else {

                prefs.edit().apply {
                    putBoolean(KEY_REMEMBER, rememberMe)
                    if (rememberMe) {
                        putString(KEY_USERNAME, username)
                    } else {
                        remove(KEY_USERNAME)
                    }
                    apply()
                }

                Toast.makeText(this, "Login Successfully", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity5::class.java)
                startActivity(intent)
                finish()
            }
        }

        val registerText = findViewById<TextView>(R.id.textView)
        registerText.setOnClickListener {
            val intent = Intent(this, MainActivity4::class.java)
            startActivity(intent)
        }
    }
}
