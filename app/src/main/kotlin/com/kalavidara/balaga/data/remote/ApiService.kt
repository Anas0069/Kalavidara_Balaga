package com.kalavidara.balaga.data.remote

import com.kalavidara.balaga.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Auth
    @POST("auth/login")
    suspend fun login(@Body credentials: Map<String, String>): Response<AuthResponse>

    @POST("auth/signup")
    suspend fun signUp(@Body userData: Map<String, Any>): Response<AuthResponse>

    @GET("users/{uid}")
    suspend fun getUser(@Path("uid") uid: String): Response<AppUser>

    // Artists
    @GET("artists")
    suspend fun getArtists(): Response<List<Artist>>

    @GET("artists/{id}")
    suspend fun getArtist(@Path("id") id: String): Response<Artist>

    @PUT("artists/{id}")
    suspend fun updateArtist(@Path("id") id: String, @Body artist: Artist): Response<Unit>

    // Bookings
    @POST("bookings")
    suspend fun submitBooking(@Body bookingData: Map<String, Any>): Response<BookingResponse>

    @GET("bookings")
    suspend fun getBookings(@Query("artistId") artistId: String?): Response<List<ArtistInquiry>>

    @PATCH("bookings/{id}")
    suspend fun updateBooking(
        @Path("id") id: String,
        @Body updates: Map<String, Any?>
    ): Response<Unit>

    // Messages
    @GET("bookings/{bookingId}/messages")
    suspend fun getMessages(@Path("bookingId") bookingId: String): Response<List<ChatMessage>>

    @POST("bookings/{bookingId}/messages")
    suspend fun sendMessage(
        @Path("bookingId") bookingId: String,
        @Body messageData: Map<String, Any>
    ): Response<Unit>

    // Gallery
    @POST("artists/{id}/gallery")
    suspend fun addGalleryImage(
        @Path("id") id: String,
        @Body imageData: Map<String, String>
    ): Response<Unit>
}

data class AuthResponse(
    val token: String,
    val user: AppUser
)

data class BookingResponse(
    val id: String
)
