package com.example.modul7sqlite

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.modul7sqlite.adapter.StudentAdapter
import com.example.modul7sqlite.db.StudentDAO
import com.example.modul7sqlite.model.Student

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var btnSave: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var studentDAO: StudentDAO
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        btnSave = findViewById(R.id.btnSave)
        recyclerView = findViewById(R.id.recyclerViewStudents)

        studentDAO = StudentDAO(this)

        adapter = StudentAdapter(
            emptyList(),
            onEdit = { student ->
                showEditDialog(student)
            },
            onDelete = { student ->
                showDeleteDialog(student)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnSave.setOnClickListener {
            addStudent()
        }

        loadStudents()
    }

    private fun addStudent() {
        val name = etName.text.toString().trim()
        val ageText = etAge.text.toString().trim()

        if (name.isEmpty() || ageText.isEmpty()) {
            Toast.makeText(this, "Lengkapi semua data!", Toast.LENGTH_SHORT).show()
            return
        }

        val age = ageText.toIntOrNull()

        if (age == null || age <= 0) {
            Toast.makeText(this, "Masukkan usia yang valid!", Toast.LENGTH_SHORT).show()
            return
        }

        val result = studentDAO.insertStudent(name, age)

        if (result != -1L) {
            Toast.makeText(this, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
            etName.text.clear()
            etAge.text.clear()
            loadStudents()
        } else {
            Toast.makeText(this, "Gagal menambahkan data", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadStudents() {
        val students = studentDAO.getAllStudents()
        adapter.updateData(students)
    }

    private fun showEditDialog(student: Student) {
        val dialogView = layoutInflater.inflate(R.layout.item_student, null)

        val inputName = EditText(this).apply {
            setText(student.name)
            hint = "Nama mahasiswa"
        }

        val inputAge = EditText(this).apply {
            setText(student.age.toString())
            hint = "Usia mahasiswa"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }

        val container = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(40, 16, 40, 0)
            addView(inputName)
            addView(inputAge)
        }

        AlertDialog.Builder(this)
            .setTitle("Edit Data Mahasiswa")
            .setView(container)
            .setPositiveButton("Simpan") { _, _ ->
                val name = inputName.text.toString().trim()
                val age = inputAge.text.toString().toIntOrNull()

                if (name.isNotEmpty() && age != null && age > 0) {
                    studentDAO.updateStudent(student.id, name, age)
                    loadStudents()
                    Toast.makeText(this, "Data berhasil diubah", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Data tidak valid", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun showDeleteDialog(student: Student) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Mahasiswa")
            .setMessage("Yakin ingin menghapus ${student.name}?")
            .setPositiveButton("Hapus") { _, _ ->
                studentDAO.deleteStudent(student.id)
                loadStudents()
                Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
