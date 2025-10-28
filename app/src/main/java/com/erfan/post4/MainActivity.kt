// MainActivity.kt
package com.erfan.post4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.erfan.post4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val daftarWarga = mutableListOf<String>()
    private var counter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Spinner
        setupSpinner()

        // Setup Tombol Simpan
        binding.btnSimpan.setOnClickListener {
            simpanData()
        }

        // Setup Tombol Reset
        binding.btnReset.setOnClickListener {
            resetData()
        }
    }

    private fun setupSpinner() {
        // Membuat adapter untuk spinner dari array di strings.xml
        ArrayAdapter.createFromResource(
            this,
            R.array.status_pernikahan_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            // Menentukan layout yang akan digunakan saat daftar pilihan muncul
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // Menerapkan adapter ke spinner
            binding.spinnerStatusNikah.adapter = adapter
        }
    }

    private fun simpanData() {
        // Mengambil data dari input fields
        val nama = binding.edtNamaLengkap.text.toString()
        val nik = binding.edtNik.text.toString()
        val kabupaten = binding.edtKabupaten.text.toString()
        val kecamatan = binding.edtKecamatan.text.toString()
        val desa = binding.edtDesa.text.toString()
        val rt = binding.edtRt.text.toString()
        val rw = binding.edtRw.text.toString()

        // Validasi input tidak boleh kosong
        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty() || desa.isEmpty() || rt.isEmpty() || rw.isEmpty()) {
            Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        // Mengambil data dari RadioGroup jenis kelamin
        val idJenisKelaminTerpilih = binding.rgJenisKelamin.checkedRadioButtonId
        val jenisKelamin = if (idJenisKelaminTerpilih != -1) {
            findViewById<RadioButton>(idJenisKelaminTerpilih).text.toString()
        } else {
            Toast.makeText(this, "Jenis kelamin harus dipilih!", Toast.LENGTH_SHORT).show()
            return
        }

        // Mengambil data dari Spinner
        val statusPernikahan = binding.spinnerStatusNikah.selectedItem.toString()

        // Membuat format teks hasil
        val dataWarga = """
            ${counter}. $nama ($jenisKelamin) - $statusPernikahan
            NIK: $nik
            Alamat: RT $rt/RW $rw, $desa, $kecamatan, $kabupaten
        """.trimIndent()

        // Menambahkan data ke list dan memperbarui tampilan
        daftarWarga.add(dataWarga)
        updateTampilanDaftarWarga()
        counter++ // Increment counter untuk nomor urut berikutnya

        // Menampilkan Toast
        Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
    }

    private fun resetData() {
        // Mengosongkan semua input fields
        binding.edtNamaLengkap.text?.clear()
        binding.edtNik.text?.clear()
        binding.edtKabupaten.text?.clear()
        binding.edtKecamatan.text?.clear()
        binding.edtDesa.text?.clear()
        binding.edtRt.text?.clear()
        binding.edtRw.text?.clear()

        // Mereset pilihan RadioGroup dan Spinner
        binding.rgJenisKelamin.clearCheck()
        binding.spinnerStatusNikah.setSelection(0)

        // Mengosongkan daftar warga dan mereset tampilan
        daftarWarga.clear()
        counter = 1
        updateTampilanDaftarWarga()

        Toast.makeText(this, "Semua data telah direset.", Toast.LENGTH_SHORT).show()
    }

    private fun updateTampilanDaftarWarga() {
        if (daftarWarga.isEmpty()) {
            binding.tvHasilData.text = "Belum ada data warga yang tersimpan."
        } else {
            // Menggabungkan semua data dalam list menjadi satu string dengan pemisah baris
            binding.tvHasilData.text = daftarWarga.joinToString("\n\n")
        }
    }
}

