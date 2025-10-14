package com.example.schoolapp.models

import android.net.Uri
import androidx.core.app.GrammaticalInflectionManagerCompat

data class EmployeeModel(
    var id: String? = null,
    var name: String? = null,
    var age: String? = null,
    var nationality: String? = null,
    var salary: String? = null,
    var gender: String? = null,
    var summary: String? = null,
    var imageUrl: String? = null
)

