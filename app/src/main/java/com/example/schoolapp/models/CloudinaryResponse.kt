package com.example.schoolapp.models

import com.cloudinary.android.ResponsiveUrl

data class CloudinaryResponse(
    val url: String,
    val secure_url: String,
    val public_id: String
)
