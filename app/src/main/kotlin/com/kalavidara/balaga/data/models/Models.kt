package com.kalavidara.balaga.data.models

import com.google.gson.annotations.SerializedName

enum class UserRole(val label: String) {
    Artist("Artist/Vendor"),
    Customer("Customer")
}

data class AppUser(
    val uid: String = "",
    val email: String = "",
    val role: String = "",
    val name: String = ""
)

data class Artist(
    val id: String,
    val troupeName: String,
    val artForm: String,
    val district: String,
    val yearsActive: Int,
    val troupeSize: Int,
    val rating: Double,
    val reviewCount: Int,
    val priceRange: String,
    val phone: String,
    val bio: String,
    val equipment: List<String>,
    val gallery: List<String>,
    val imageUrl: String,
    val galleryImages: List<String>,
    val availability: String
)

data class BookingInquiry(
    val customerName: String,
    val eventDate: String,
    val eventType: String,
    val location: String,
    val budget: String
)

data class CustomerReview(
    val customerName: String,
    val bookingType: String,
    val reviewDate: String,
    val rating: Int,
    val comment: String
)

data class ArtistInquiry(
    val id: String,
    val title: String,
    val artistName: String,
    val customer: String,
    val location: String,
    val date: String,
    val status: String,
    val artistAvailable: Boolean?,
    val artistMessage: String,
    val timestamp: String,
    val createdAtMillis: Long
)

data class ChatMessage(
    val id: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val text: String = "",
    val timestamp: Long = 0L,
    val isFromMe: Boolean = false
)
