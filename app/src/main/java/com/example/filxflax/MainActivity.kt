package com.example.filxflax

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private val client = OkHttpClient()
    private val baseUrl = "https://reqres.in/api/"

    private val apiKey = "reqres-free-v1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnLogin.setOnClickListener {
            makeRequest("login", etEmail.text.toString(), etPassword.text.toString())
        }

        btnRegister.setOnClickListener {
            makeRequest("register", etEmail.text.toString(), etPassword.text.toString())
        }
    }

    private fun makeRequest(endpoint: String, email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            return
        }

        val url = "$baseUrl$endpoint"
        val json = JSONObject()
        json.put("email", email)
        json.put("password", password)

        val body = json.toString()
            .toRequestBody("application/json; charset=utf-8".toMediaTypeOrNull())

        val request = Request.Builder()
            .url(url)
            .addHeader("x-api-key", apiKey)
            .post(body)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val responseBody = response.body?.string()
                runOnUiThread {
                    if (response.isSuccessful && responseBody != null) {
                        val jsonResponse = JSONObject(responseBody)
                        val token = jsonResponse.optString("token", "")

                        if (token.isNotEmpty()) {
                            Toast.makeText(this@MainActivity, "$endpoint success!", Toast.LENGTH_SHORT).show()
                            val intent = Intent(this@MainActivity, DashboardActivity::class.java)
                            intent.putExtra("token", token)
                            startActivity(intent)
                            finish()
                        } else {
                            Toast.makeText(this@MainActivity, "Unexpected response!", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        val errorMsg = try {
                            val errorJson = JSONObject(responseBody ?: "")
                            errorJson.optString("error", "Unknown error")
                        } catch (e: Exception) {
                            "Something went wrong!"
                        }
                        Toast.makeText(this@MainActivity, "$endpoint failed: $errorMsg", Toast.LENGTH_LONG).show()
                    }
                }
            }
        })
    }
}
