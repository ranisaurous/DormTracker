package com.example.dormtracker.trackerui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dormtracker.R
import com.example.dormtracker.databinding.AdminLoginBinding
import com.example.dormtracker.utils.toast
import com.google.firebase.auth.FirebaseAuth

class AdminLoginActivity : AppCompatActivity() {

    private lateinit var binding: AdminLoginBinding
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if admin is already logged in
        if (auth.currentUser != null) {
            startActivity(Intent(this, AdminDashboardActivity::class.java))
            finish()
        }

        binding = AdminLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.loginBtn.setOnClickListener {

            val email = binding.email.text.toString().trim()
            val password = binding.password.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                toast(getString(R.string.enter_credentials))
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                    finish()
                }
                .addOnFailureListener {
                    toast(it.message ?: getString(R.string.login_failed))
                }
        }
    }
}
