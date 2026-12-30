package com.example.modul8webservice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var btnSendData: Button
    private lateinit var btnFetchData: Button
    private lateinit var tvResponse: TextView

    private lateinit var apiService: ApiService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        btnSendData = findViewById(R.id.btnSendData)
        btnFetchData = findViewById(R.id.btnFetchData)
        tvResponse = findViewById(R.id.tvResponse)

        val retrofit = Retrofit.Builder()
            .baseUrl("http://192.168.0.2:3000/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        apiService = retrofit.create(ApiService::class.java)

        btnSendData.setOnClickListener {
            sendData()
        }

        btnFetchData.setOnClickListener {
            fetchData()
        }
    }

    private fun sendData() {
        val name = etName.text.toString().trim()

        if (name.isEmpty()) {
            etName.error = "Nama tidak boleh kosong"
            return
        }

        apiService.sendData(PostRequest(name))
            .enqueue(object : retrofit2.Callback<ApiResponse> {

                override fun onResponse(
                    call: retrofit2.Call<ApiResponse>,
                    response: retrofit2.Response<ApiResponse>
                ) {
                    if (response.isSuccessful) {
                        tvResponse.text = response.body()?.message
                        Toast.makeText(
                            this@MainActivity,
                            "Data berhasil dikirim",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        tvResponse.text = "Gagal mengirim data: ${response.code()}"
                    }
                }

                override fun onFailure(
                    call: retrofit2.Call<ApiResponse>,
                    t: Throwable
                ) {
                    tvResponse.text = "Koneksi gagal: ${t.message}"
                }
            })
    }

    private fun fetchData() {
        apiService.getData()
            .enqueue(object : retrofit2.Callback<ApiResponse> {

                override fun onResponse(
                    call: retrofit2.Call<ApiResponse>,
                    response: retrofit2.Response<ApiResponse>
                ) {
                    if (response.isSuccessful) {
                        val result = response.body()

                        tvResponse.text = buildString {
                            appendLine(result?.message ?: "Data berhasil diambil")
                            appendLine()

                            result?.data?.forEach {
                                appendLine("ID: ${it.id}")
                                appendLine("Nama: ${it.name}")
                                appendLine()
                            }
                        }
                    } else {
                        tvResponse.text = "Gagal mengambil data: ${response.code()}"
                    }
                }

                override fun onFailure(
                    call: retrofit2.Call<ApiResponse>,
                    t: Throwable
                ) {
                    tvResponse.text = "Koneksi gagal: ${t.message}"
                }
            })
    }
}
