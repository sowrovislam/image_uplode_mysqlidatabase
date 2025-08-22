package com.example.image_uplodeserver

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {
    @Multipart
    @POST("upload_image.php") // Replace with your endpoint
    fun uploadImage(
        @Part image: MultipartBody.Part,
        @Part("image_name") imageName: RequestBody
    ): Call<UploadResponse>
}