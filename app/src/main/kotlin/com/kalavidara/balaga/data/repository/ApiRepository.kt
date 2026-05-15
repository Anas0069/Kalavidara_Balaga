package com.kalavidara.balaga.data.repository

import android.util.Log
import com.kalavidara.balaga.data.models.*
import com.kalavidara.balaga.data.remote.RetrofitClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.delay

class ApiRepository {
    private val api = RetrofitClient.apiService
    private val TAG = "ApiRepository"

    private var currentUserId: String? = null

    fun getCurrentUserId(): String? = currentUserId

    suspend fun login(email: String, pass: String, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        try {
            val response = api.login(mapOf("email" to email, "password" to pass))
            if (response.isSuccessful && response.body() != null) {
                val authData = response.body()!!
                RetrofitClient.setToken(authData.token)
                currentUserId = authData.user.uid
                onSuccess()
            } else {
                onError(Exception("Login failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            onError(e)
        }
    }

    suspend fun signUp(email: String, pass: String, name: String, role: UserRole, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        try {
            val userData = mapOf(
                "email" to email,
                "password" to pass,
                "name" to name,
                "role" to role.name
            )
            val response = api.signUp(userData)
            if (response.isSuccessful && response.body() != null) {
                val authData = response.body()!!
                RetrofitClient.setToken(authData.token)
                currentUserId = authData.user.uid
                onSuccess()
            } else {
                onError(Exception("SignUp failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            onError(e)
        }
    }

    suspend fun getUserRole(uid: String): UserRole? {
        return try {
            val response = api.getUser(uid)
            if (response.isSuccessful) {
                response.body()?.role?.let { UserRole.valueOf(it) }
            } else null
        } catch (e: Exception) {
            null
        }
    }

    fun listenArtists(): Flow<List<Artist>> = flow {
        while (true) {
            try {
                val response = api.getArtists()
                if (response.isSuccessful) {
                    emit(response.body().orEmpty())
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error fetching artists", e)
            }
            delay(30000) // Poll every 30 seconds as a replacement for real-time listeners
        }
    }

    suspend fun submitBooking(
        artist: Artist,
        inquiry: BookingInquiry,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            val data = mapOf(
                "artistId" to artist.id,
                "artistName" to artist.troupeName,
                "artForm" to artist.artForm,
                "customerName" to inquiry.customerName,
                "eventDate" to inquiry.eventDate,
                "eventType" to inquiry.eventType,
                "location" to inquiry.location,
                "budget" to inquiry.budget
            )
            val response = api.submitBooking(data)
            if (response.isSuccessful) {
                onSuccess(response.body()?.id ?: "")
            } else {
                onError(Exception("Submit booking failed"))
            }
        } catch (e: Exception) {
            onError(e)
        }
    }

    fun listenBookingInquiries(artistId: String? = null): Flow<List<ArtistInquiry>> = flow {
        while (true) {
            try {
                val response = api.getBookings(artistId)
                if (response.isSuccessful) {
                    emit(response.body().orEmpty())
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error fetching bookings", e)
            }
            delay(30000)
        }
    }

    suspend fun updateBookingInquiry(
        inquiryId: String,
        status: String? = null,
        artistAvailable: Boolean? = null,
        artistMessage: String? = null,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            val updates = mutableMapOf<String, Any?>()
            status?.let { updates["status"] = it }
            artistAvailable?.let { updates["artistAvailable"] = it }
            artistMessage?.let { updates["artistMessage"] = it }

            val response = api.updateBooking(inquiryId, updates)
            if (response.isSuccessful) onSuccess() else onError(Exception("Update failed"))
        } catch (e: Exception) {
            onError(e)
        }
    }

    suspend fun getArtist(artistId: String): Artist? {
        return try {
            val response = api.getArtist(artistId)
            if (response.isSuccessful) response.body() else null
        } catch (e: Exception) {
            null
        }
    }

    suspend fun saveArtistProfile(artist: Artist, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        try {
            val response = api.updateArtist(artist.id, artist)
            if (response.isSuccessful) onSuccess() else onError(Exception("Save profile failed"))
        } catch (e: Exception) {
            onError(e)
        }
    }

    fun listenMessages(bookingId: String): Flow<List<ChatMessage>> = flow {
        while (true) {
            try {
                val response = api.getMessages(bookingId)
                if (response.isSuccessful) {
                    emit(response.body().orEmpty())
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error fetching messages", e)
            }
            delay(5000) // Poll more frequently for chat
        }
    }

    suspend fun sendMessage(
        bookingId: String,
        senderId: String,
        senderName: String,
        text: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            val data = mapOf(
                "senderId" to senderId,
                "senderName" to senderName,
                "text" to text
            )
            val response = api.sendMessage(bookingId, data)
            if (response.isSuccessful) onSuccess() else onError(Exception("Send message failed"))
        } catch (e: Exception) {
            onError(e)
        }
    }

    fun signOut() {
        RetrofitClient.setToken(null)
        currentUserId = null
    }
}
