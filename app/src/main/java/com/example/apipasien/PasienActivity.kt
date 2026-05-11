package com.example.apipasien

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apipasien.adapter.PasienAdapter
import com.example.apipasien.databinding.ActivityPasienBinding
import com.example.apipasien.model.PasienResponse
import com.example.apipasien.network.RetrofitClient
import com.example.apipasien.utils.SessionManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PasienActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPasienBinding
    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPasienBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = SessionManager(this)

        tampilNamaUser()

        binding.btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }

        getDataPasien()
    }

    private fun showLogoutConfirmation() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Konfirmasi Logout")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Logout") { _, _ ->
                session.clearSession()
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun tampilNamaUser() {

        val namaUser = session.getName()

        binding.tvUser.text = "Halo, $namaUser"
    }

    private fun getDataPasien() {

        binding.progressBar.visibility = View.VISIBLE

        val token = "Bearer ${session.getToken()}"

        RetrofitClient.instance
            .getPasien(token)
            .enqueue(object : Callback<PasienResponse> {

                override fun onResponse(
                    call: Call<PasienResponse>,
                    response: Response<PasienResponse>
                ) {

                    binding.progressBar.visibility = View.GONE

                    if (response.isSuccessful) {

                        val responseBody = response.body()

                        if (responseBody != null) {

                            val dataPasien =
                                responseBody.data

                            val adapter =
                                PasienAdapter(dataPasien)

                            binding.rvPasien.layoutManager =
                                LinearLayoutManager(
                                    this@PasienActivity
                                )

                            binding.rvPasien.adapter =
                                adapter
                        }

                    } else {

                        Toast.makeText(
                            this@PasienActivity,
                            "Gagal mengambil data pasien",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<PasienResponse>,
                    t: Throwable
                ) {

                    binding.progressBar.visibility =
                        View.GONE

                    Toast.makeText(
                        this@PasienActivity,
                        t.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}