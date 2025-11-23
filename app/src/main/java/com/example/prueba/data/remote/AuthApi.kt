package com.example.prueba.data.remote

import com.example.prueba.data.remote.dto.LoginRequest
import com.example.prueba.data.remote.dto.LoginResponse
import com.example.prueba.data.remote.dto.RegisterRequest
import com.example.prueba.data.remote.dto.RegisterResponse
import com.example.prueba.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login") // o "/auth/login" según cómo definiste BASE_URL
    suspend fun login(@Body body: LoginRequest): LoginResponse

    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): RegisterResponse

    @GET("profile")
    suspend fun profile(
        @Header("Authorization") auth: String
    ): UserDto
}
