package com.example.modul7sqlite.db

import android.content.ContentValues
import android.content.Context
import com.example.modul7sqlite.model.Student

class StudentDAO(context: Context) {

    private val dbHelper = MyDatabaseHelper(context)

    // Menambahkan data mahasiswa
    fun insertStudent(name: String, age: Int): Long {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(MyDatabaseHelper.COLUMN_NAME, name)
            put(MyDatabaseHelper.COLUMN_AGE, age)
        }

        return db.insert(MyDatabaseHelper.TABLE_NAME, null, values)
    }

    // Mengambil semua data mahasiswa
    fun getAllStudents(): List<Student> {
        val students = mutableListOf<Student>()
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${MyDatabaseHelper.TABLE_NAME}",
            null
        )

        cursor.use {
            while (it.moveToNext()) {
                students.add(
                    Student(
                        id = it.getInt(it.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_ID)),
                        name = it.getString(it.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_NAME)),
                        age = it.getInt(it.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_AGE))
                    )
                )
            }
        }

        return students
    }

    // Mengubah data mahasiswa
    fun updateStudent(id: Int, name: String, age: Int): Int {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(MyDatabaseHelper.COLUMN_NAME, name)
            put(MyDatabaseHelper.COLUMN_AGE, age)
        }

        return db.update(
            MyDatabaseHelper.TABLE_NAME,
            values,
            "${MyDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(id.toString())
        )
    }

    // Menghapus data mahasiswa
    fun deleteStudent(id: Int): Int {
        val db = dbHelper.writableDatabase

        return db.delete(
            MyDatabaseHelper.TABLE_NAME,
            "${MyDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(id.toString())
        )
    }
}