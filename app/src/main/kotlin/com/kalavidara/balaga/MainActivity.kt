@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.kalavidara.balaga

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.text.style.TextAlign
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import com.kalavidara.balaga.ui.theme.KalavidaraBalagaTheme
import com.kalavidara.balaga.data.models.*
import com.kalavidara.balaga.data.repository.ApiRepository
import com.kalavidara.balaga.data.remote.RetrofitClient
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

private const val TAG = "KalavidaraBalaga"

/** Firebase treats leading/trailing spaces as an invalid email ("badly formatted"). */
private fun normalizeEmail(raw: String) = raw.trim()

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KalavidaraBalagaTheme {
                CulturalBackdrop {
                    KalavidaraBalagaApp()
                }
            }
        }
    }
}

private object Routes {
    const val Splash = "splash"
    const val Role = "role"
    const val Login = "login"
    const val SignUp = "signup"
    const val CustomerHome = "customer_home"
    const val ArtistHome = "artist_home"
    const val ArtistDetail = "artist_detail"
    const val Booking = "booking"
    const val Bookings = "bookings"
    const val Gallery = "gallery"
    const val Profile = "profile"
    const val EditProfile = "edit_profile"
    const val PrivacySecurity = "privacy_security"
    const val AppPreferences = "app_preferences"
    const val Language = "language"
    const val Reviews = "reviews"
    const val Earnings = "earnings"
    const val History = "history"
    const val Chat = "chat"

    fun artistDetail(artistId: String) = "$ArtistDetail/${Uri.encode(artistId)}"
    fun booking(artistId: String) = "$Booking/${Uri.encode(artistId)}"
    fun chat(bookingId: String) = "$Chat/${Uri.encode(bookingId)}"
}



private fun List<String>.toggleFavorite(artistId: String): List<String> =
    if (artistId in this) filterNot { it == artistId } else this + artistId

@Composable
private fun appOutlinedTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = MaterialTheme.colorScheme.onSurface,
    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
    disabledTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
    errorTextColor = MaterialTheme.colorScheme.onSurface,
    focusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
    errorLabelColor = MaterialTheme.colorScheme.error,
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
    errorBorderColor = MaterialTheme.colorScheme.error,
    cursorColor = MaterialTheme.colorScheme.primary,
    focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
    focusedPrefixColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unfocusedPrefixColor = MaterialTheme.colorScheme.onSurfaceVariant,
    focusedSuffixColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unfocusedSuffixColor = MaterialTheme.colorScheme.onSurfaceVariant
)

@Composable
private fun CulturalBackdrop(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0F1623),
                        Color(0xFF142033),
                        Color(0xFF1A2535)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val motifColor = Color(0xFFC9A84C).copy(alpha = 0.06f)
            val step = 120.dp.toPx()
            val towerWidth = 42.dp.toPx()
            val towerHeight = 58.dp.toPx()
            var y = -towerHeight
            while (y < size.height + towerHeight) {
                var x = -towerWidth
                while (x < size.width + towerWidth) {
                    val baseY = y + towerHeight
                    val towerPath = Path().apply {
                        moveTo(x + towerWidth * 0.5f, y)
                        lineTo(x + towerWidth * 0.16f, y + towerHeight * 0.38f)
                        lineTo(x + towerWidth * 0.84f, y + towerHeight * 0.38f)
                        close()
                    }
                    drawPath(towerPath, color = motifColor, style = Stroke(width = 1.dp.toPx()))
                    drawLine(
                        color = motifColor,
                        start = androidx.compose.ui.geometry.Offset(x + towerWidth * 0.2f, baseY),
                        end = androidx.compose.ui.geometry.Offset(x + towerWidth * 0.8f, baseY),
                        strokeWidth = 1.dp.toPx()
                    )
                    x += step
                }
                y += step * 0.72f
            }
        }
        content()
    }
}

private class FirestoreRepository {
    private val db: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    private val auth: com.google.firebase.auth.FirebaseAuth by lazy { com.google.firebase.auth.FirebaseAuth.getInstance() }

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    fun signOut() {
        Log.d(TAG, "Auth: signOut()")
        auth.signOut()
    }

    fun login(email: String, pass: String, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        val emailNorm = normalizeEmail(email)
        Log.d(TAG, "Auth: login attempt email=$emailNorm")
        auth.signInWithEmailAndPassword(emailNorm, pass)
            .addOnSuccessListener {
                Log.d(TAG, "Auth: login success uid=${it.user?.uid}")
                onSuccess()
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Auth: login failed", e)
                onError(e)
            }
    }

    fun signUp(email: String, pass: String, name: String, role: UserRole, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        val emailNorm = normalizeEmail(email)
        val n = name.trim()
        Log.d(TAG, "Auth: signUp attempt email=$emailNorm role=${role.name}")
        auth.createUserWithEmailAndPassword(emailNorm, pass)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid ?: return@addOnSuccessListener
                val user = AppUser(uid = uid, email = emailNorm, role = role.name, name = n)
                db.collection("users").document(uid).set(user)
                    .addOnSuccessListener {
                        Log.d(TAG, "Auth: signUp success uid=$uid Firestore users doc written")
                        onSuccess()
                    }
                    .addOnFailureListener { e ->
                        Log.e(TAG, "Auth: signUp Firestore write failed uid=$uid", e)
                        onError(e)
                    }
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Auth: signUp FirebaseAuth failed", e)
                onError(e)
            }
    }

    fun getUserRole(uid: String, onRole: (UserRole?) -> Unit) {
        db.collection("users").document(uid).get()
            .addOnSuccessListener { doc ->
                if (!doc.exists()) {
                    Log.w(TAG, "getUserRole: no users/$uid document (create user doc on sign-up)")
                    onRole(null)
                    return@addOnSuccessListener
                }
                val roleStr = doc.getString("role")
                val role = roleStr?.let { raw ->
                    try {
                        UserRole.valueOf(raw)
                    } catch (e: IllegalArgumentException) {
                        Log.e(TAG, "getUserRole: invalid role value '$raw' (expected Artist or Customer)", e)
                        null
                    }
                }
                Log.d(TAG, "getUserRole: uid=$uid raw=$roleStr -> $role")
                onRole(role)
            }
            .addOnFailureListener { e ->
                Log.e(TAG, "getUserRole: Firestore read failed for $uid", e)
                onRole(null)
            }
    }

    suspend fun awaitUserRole(uid: String): UserRole? = suspendCancellableCoroutine { continuation ->
        getUserRole(uid) { role -> continuation.resume(role) }
    }

    fun listenArtists(onArtists: (List<Artist>) -> Unit, onError: (Exception) -> Unit): ListenerRegistration {
        return db.collection("artists").addSnapshotListener { snapshot, error ->
            if (error != null) {
                onError(error)
                return@addSnapshotListener
            }

            val artists = snapshot
                ?.documents
                ?.mapNotNull { document ->
                    val id = document.getString("id") ?: document.id
                    val troupeName = document.getString("troupeName") ?: return@mapNotNull null
                    Artist(
                        id = id,
                        troupeName = troupeName,
                        artForm = document.getString("artForm").orEmpty(),
                        district = document.getString("district").orEmpty(),
                        yearsActive = document.getLong("yearsActive")?.toInt() ?: 0,
                        troupeSize = document.getLong("troupeSize")?.toInt() ?: 0,
                        rating = document.getDouble("rating") ?: 0.0,
                        reviewCount = document.getLong("reviewCount")?.toInt() ?: 0,
                        priceRange = document.getString("priceRange").orEmpty(),
                        phone = document.getString("phone").orEmpty(),
                        bio = document.getString("bio").orEmpty(),
                        equipment = document.getStringList("equipment"),
                        gallery = document.getStringList("gallery"),
                        imageUrl = document.getString("imageUrl") ?: defaultImageForArtForm(document.getString("artForm").orEmpty()),
                        galleryImages = document.getStringList("galleryImages").ifEmpty {
                            defaultGalleryForArtForm(document.getString("artForm").orEmpty())
                        },
                        availability = document.getString("availability") ?: "Available"
                    )
                }
                .orEmpty()

            onArtists(artists)
        }
    }

    fun submitBooking(
        artist: Artist,
        inquiry: BookingInquiry,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {
        val data = mapOf(
            "artistId" to artist.id,
            "artistName" to artist.troupeName,
            "artForm" to artist.artForm,
            "customerName" to inquiry.customerName,
            "eventDate" to inquiry.eventDate,
            "eventType" to inquiry.eventType,
            "location" to inquiry.location,
            "budget" to inquiry.budget,
            "status" to "pending",
            "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )

        db.collection("bookings")
            .add(data)
            .addOnSuccessListener { document -> onSuccess(document.id) }
            .addOnFailureListener(onError)
    }

    fun listenBookingInquiries(
        artistId: String? = null,
        onInquiries: (List<ArtistInquiry>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        val query: Query = artistId
            ?.takeIf { it.isNotBlank() }
            ?.let { db.collection("bookings").whereEqualTo("artistId", it) }
            ?: db.collection("bookings")

        return query
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                val inquiries = snapshot
                    ?.documents
                    ?.map { document ->
                        val createdDate = document.getTimestamp("createdAt")?.toDate()
                        ArtistInquiry(
                            id = document.id,
                            title = document.getString("eventType").orEmpty().ifBlank { "Booking inquiry" },
                            artistName = document.getString("artistName").orEmpty().ifBlank { "Selected artist" },
                            customer = document.getString("customerName").orEmpty().ifBlank { "Customer inquiry" },
                            location = document.getString("location").orEmpty().ifBlank { "Location pending" },
                            date = document.getString("eventDate").orEmpty().ifBlank { "Date pending" },
                            status = document.getString("status").orEmpty().ifBlank { "pending" },
                            artistAvailable = document.getBoolean("artistAvailable"),
                            artistMessage = document.getString("artistMessage").orEmpty(),
                            timestamp = createdDate?.let { formatInquiryTimestamp(it) } ?: "Just now",
                            createdAtMillis = createdDate?.time ?: 0L
                        )
                    }
                    ?.sortedByDescending { it.createdAtMillis }
                    .orEmpty()

                onInquiries(inquiries)
            }
    }

    fun updateBookingInquiry(
        inquiryId: String,
        status: String? = null,
        artistAvailable: Boolean? = null,
        artistMessage: String? = null,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val updates = mutableMapOf<String, Any>(
            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )
        status?.let { updates["status"] = it }
        artistAvailable?.let { updates["artistAvailable"] = it }
        artistMessage?.let { updates["artistMessage"] = it }

        db.collection("bookings")
            .document(inquiryId)
            .update(updates)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun getArtist(artistId: String, onArtist: (Artist?) -> Unit, onError: (Exception) -> Unit) {
        db.collection("artists").document(artistId).get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val id = document.getString("id") ?: document.id
                    val artist = Artist(
                        id = id,
                        troupeName = document.getString("troupeName").orEmpty(),
                        artForm = document.getString("artForm").orEmpty(),
                        district = document.getString("district").orEmpty(),
                        yearsActive = document.getLong("yearsActive")?.toInt() ?: 0,
                        troupeSize = document.getLong("troupeSize")?.toInt() ?: 0,
                        rating = document.getDouble("rating") ?: 0.0,
                        reviewCount = document.getLong("reviewCount")?.toInt() ?: 0,
                        priceRange = document.getString("priceRange").orEmpty(),
                        phone = document.getString("phone").orEmpty(),
                        bio = document.getString("bio").orEmpty(),
                        equipment = document.getStringList("equipment"),
                        gallery = document.getStringList("gallery"),
                        imageUrl = document.getString("imageUrl") ?: defaultImageForArtForm(document.getString("artForm").orEmpty()),
                        galleryImages = document.getStringList("galleryImages").ifEmpty {
                            defaultGalleryForArtForm(document.getString("artForm").orEmpty())
                        },
                        availability = document.getString("availability") ?: "Available"
                    )
                    onArtist(artist)
                } else {
                    onArtist(null)
                }
            }
            .addOnFailureListener(onError)
    }

    fun saveArtistProfile(artist: Artist, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        val data = mapOf(
            "id" to artist.id,
            "troupeName" to artist.troupeName,
            "artForm" to artist.artForm,
            "district" to artist.district,
            "yearsActive" to artist.yearsActive,
            "troupeSize" to artist.troupeSize,
            "rating" to artist.rating,
            "reviewCount" to artist.reviewCount,
            "priceRange" to artist.priceRange,
            "phone" to artist.phone,
            "bio" to artist.bio,
            "equipment" to artist.equipment,
            "gallery" to artist.gallery,
            "imageUrl" to artist.imageUrl,
            "galleryImages" to artist.galleryImages,
            "availability" to artist.availability,
            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )
        db.collection("artists").document(artist.id).set(data)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun uploadGalleryImage(
        artistId: String,
        imageUri: Uri,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {
        val storageRef = FirebaseStorage.getInstance().reference
        val imageRef = storageRef.child("artists/$artistId/gallery/${System.currentTimeMillis()}.jpg")

        imageRef.putFile(imageUri)
            .addOnSuccessListener {
                imageRef.downloadUrl.addOnSuccessListener { uri ->
                    // After uploading to storage, update the artist's galleryImages array in Firestore
                    addGalleryImage(artistId, uri.toString(), {
                        onSuccess(uri.toString())
                    }, onError)
                }
            }
            .addOnFailureListener(onError)
    }

    fun addGalleryImage(artistId: String, imageUrl: String, onSuccess: () -> Unit, onError: (Exception) -> Unit) {
        db.collection("artists").document(artistId)
            .update("galleryImages", com.google.firebase.firestore.FieldValue.arrayUnion(imageUrl))
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun listenMessages(
        bookingId: String,
        currentUserId: String,
        onMessages: (List<ChatMessage>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        return db.collection("bookings")
            .document(bookingId)
            .collection("messages")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                val messages = snapshot?.documents?.mapNotNull { doc ->
                    val senderId = doc.getString("senderId").orEmpty()
                    ChatMessage(
                        id = doc.id,
                        senderId = senderId,
                        senderName = doc.getString("senderName").orEmpty(),
                        text = doc.getString("text").orEmpty(),
                        timestamp = doc.getLong("timestamp") ?: 0L,
                        isFromMe = senderId == currentUserId
                    )
                }.orEmpty()

                onMessages(messages)
            }
    }

    fun sendMessage(
        bookingId: String,
        senderId: String,
        senderName: String,
        text: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val data = mapOf(
            "senderId" to senderId,
            "senderName" to senderName,
            "text" to text,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("bookings")
            .document(bookingId)
            .collection("messages")
            .add(data)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    private fun com.google.firebase.firestore.DocumentSnapshot.getStringList(field: String): List<String> {
        return (get(field) as? List<*>)?.filterIsInstance<String>().orEmpty()
    }
}

private object CulturalImages {
    const val Dollu = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Dollu_Kunitha_Dance.jpg"
    const val DolluTwo = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Dollu_Kunitha_10.jpg"
    const val Yakshagana = "https://commons.wikimedia.org/wiki/Special:Redirect/file/%22Yakshagana%22.jpg"
    const val Veeragase = "https://commons.wikimedia.org/wiki/Special:Redirect/file/8.Men_Perforning_a_Tribal_Dance_Veeragase.jpg"
    const val Kamsale = "https://commons.wikimedia.org/wiki/Special:Redirect/file/4.Men_Perforning_a_Tribal_Dance_Kamsale_Nuthrya.jpg"
    const val KamsaleTwo = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Kamsale1.jpg"
    const val Pooja = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Pooja_Kunitha.jpg"
}

private fun defaultImageForArtForm(artForm: String): String {
    return when (artForm) {
        "Dollu Kunitha" -> CulturalImages.Dollu
        "Yakshagana" -> CulturalImages.Yakshagana
        "Veeragase" -> CulturalImages.Veeragase
        "Kamsale" -> CulturalImages.Kamsale
        "Pooja Kunitha" -> CulturalImages.Pooja
        else -> CulturalImages.KamsaleTwo
    }
}

private fun defaultGalleryForArtForm(artForm: String): List<String> {
    return when (artForm) {
        "Dollu Kunitha" -> listOf(CulturalImages.Dollu, CulturalImages.DolluTwo, CulturalImages.Dollu)
        "Yakshagana" -> listOf(CulturalImages.Yakshagana, CulturalImages.Yakshagana, CulturalImages.Yakshagana)
        "Veeragase" -> listOf(CulturalImages.Veeragase, CulturalImages.Veeragase, CulturalImages.Veeragase)
        "Kamsale" -> listOf(CulturalImages.Kamsale, CulturalImages.KamsaleTwo, CulturalImages.Kamsale)
        "Pooja Kunitha" -> listOf(CulturalImages.Pooja, CulturalImages.Pooja, CulturalImages.Pooja)
        else -> listOf(CulturalImages.KamsaleTwo, CulturalImages.Kamsale, CulturalImages.Pooja)
    }
}

private object SampleData {
    val artForms = listOf(
        "All",
        "Dollu Kunitha",
        "Yakshagana",
        "Veeragase",
        "Kamsale",
        "Gamaka",
        "Pooja Kunitha",
        "Sugama Sangeetha",
        "Goravara Kunitha"
    )

    val artists = listOf(
        Artist(
            id = "dollu-shakti",
            troupeName = "Sri Shakti Dollu Troupe",
            artForm = "Dollu Kunitha",
            district = "Bengaluru Rural",
            yearsActive = 22,
            troupeSize = 12,
            rating = 4.9,
            reviewCount = 128,
            priceRange = "₹25,000 - ₹55,000",
            phone = "9448012345",
            bio = "Award-winning troupe specializing in energetic Dollu performances for grand weddings, temple festivals, and international cultural exchanges. Known for their synchronized rhythms and vibrant traditional attire.",
            equipment = listOf("Custom Dollu Drums x 12", "Traditional Uniforms", "Portable Sound System"),
            gallery = listOf("Temple Festival", "Wedding Procession", "State Award Ceremony"),
            imageUrl = CulturalImages.Dollu,
            galleryImages = defaultGalleryForArtForm("Dollu Kunitha"),
            availability = "Available for May"
        ),
        Artist(
            id = "yaksha-ranga",
            troupeName = "Karavali Yakshagana Mandali",
            artForm = "Yakshagana",
            district = "Udupi",
            yearsActive = 40,
            troupeSize = 18,
            rating = 4.9,
            reviewCount = 215,
            priceRange = "₹45,000 - ₹90,000",
            phone = "9448123456",
            bio = "Preserving the pristine tradition of Tenkutittu Yakshagana for four decades. We offer mythological performances (Prasangas) with elaborate makeup, resonant Bhagavatike, and dynamic dance movements.",
            equipment = listOf("Traditional Costumes", "Chande & Maddale", "Custom Stage Backdrop", "Makeup Team"),
            gallery = listOf("Abhimanyu Story", "Makeup Room", "Temple Courtyard"),
            imageUrl = CulturalImages.Yakshagana,
            galleryImages = defaultGalleryForArtForm("Yakshagana"),
            availability = "3 dates left in June"
        ),
        Artist(
            id = "veera-nada",
            troupeName = "Shiva Nada Veeragase Team",
            artForm = "Veeragase",
            district = "Mysuru",
            yearsActive = 15,
            troupeSize = 8,
            rating = 4.7,
            reviewCount = 76,
            priceRange = "₹18,000 - ₹35,000",
            phone = "9448234567",
            bio = "Specialists in the heroic dance form of Veeragase. Our performances during Mysuru Dasara and private religious events are marked by discipline, powerful narration, and authentic traditional costumes.",
            equipment = listOf("Sword & Shield Props", "Traditional Headgear", "Percussion Support"),
            gallery = listOf("Dasara Procession", "Chamundi Hill Event"),
            imageUrl = CulturalImages.Veeragase,
            galleryImages = defaultGalleryForArtForm("Veeragase"),
            availability = "Available"
        ),
        Artist(
            id = "kamsale-jyothi",
            troupeName = "Mahadeshwara Kamsale Sangha",
            artForm = "Kamsale",
            district = "Chamarajanagar",
            yearsActive = 28,
            troupeSize = 10,
            rating = 4.8,
            reviewCount = 92,
            priceRange = "₹20,000 - ₹40,000",
            phone = "9448345678",
            bio = "Devotional folk artists dedicated to Lord Mahadeshwara. Our Kamsale performance combines rhythmic cymbal play with acrobatic movements, perfect for spiritual and cultural gatherings.",
            equipment = listOf("Brass Kamsale Pairs", "Saffron Attire", "Tambura"),
            gallery = listOf("Male Mahadeshwara Hills", "Folk Festival"),
            imageUrl = CulturalImages.Kamsale,
            galleryImages = defaultGalleryForArtForm("Kamsale"),
            availability = "Weekends only"
        ),
        Artist(
            id = "gamaka-sampada",
            troupeName = "Kavya Gamaka Parishat",
            artForm = "Gamaka",
            district = "Shivamogga",
            yearsActive = 25,
            troupeSize = 2,
            rating = 4.9,
            reviewCount = 54,
            priceRange = "₹12,000 - ₹25,000",
            phone = "9448456789",
            bio = "Expert storytellers presenting the beauty of Kannada literature through Gamaka. We bring classical epics like Pampa Bharata and Kumaravyasa Bharata to life through soulful narration.",
            equipment = listOf("Mic System", "Classical Scripts"),
            gallery = listOf("Literature Fest", "School Workshop"),
            imageUrl = CulturalImages.KamsaleTwo,
            galleryImages = defaultGalleryForArtForm("Gamaka"),
            availability = "Available"
        )
    )
}


@Composable
private fun KalavidaraBalagaApp() {
    val navController = rememberNavController()
    var selectedRole by rememberSaveable { mutableStateOf(UserRole.Customer.name) }
    val firestoreRepository = remember { FirestoreRepository() }
    var artists by remember { mutableStateOf(SampleData.artists) }
    var artistSource by remember { mutableStateOf("Sample data") }
    var favoriteArtistIds by rememberSaveable { mutableStateOf(emptyList<String>()) }
    var customerBookingIds by rememberSaveable { mutableStateOf(emptyList<String>()) }

    DisposableEffect(firestoreRepository) {
        val registration = firestoreRepository.listenArtists(
            onArtists = { firestoreArtists ->
                if (firestoreArtists.isNotEmpty()) {
                    artists = firestoreArtists
                    artistSource = "Firestore"
                } else {
                    artists = SampleData.artists
                    artistSource = "Sample data"
                }
            },
            onError = { e ->
                Log.w(TAG, "listenArtists: falling back to sample data", e)
                artists = SampleData.artists
                artistSource = "Sample data"
            }
        )

        onDispose { registration.remove() }
    }

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen(
                repository = firestoreRepository,
                onUnauthenticated = {
                    Log.d(TAG, "Nav: splash -> role selection")
                    navController.navigateAndClear(Routes.Role)
                },
                onAuthenticated = { role ->
                    selectedRole = role.name
                    val dest = if (role == UserRole.Artist) Routes.ArtistHome else Routes.CustomerHome
                    Log.d(TAG, "Nav: splash -> $dest (role=${role.name})")
                    navController.navigateAndClear(dest)
                }
            )
        }
        composable(Routes.Role) {
            RoleSelectionScreen(
                selectedRole = UserRole.valueOf(selectedRole),
                onRoleSelected = { selectedRole = it.name },
                onContinue = { navController.navigate(Routes.Login) }
            )
        }
        composable(Routes.Login) {
            EmailLoginScreen(
                role = UserRole.valueOf(selectedRole),
                repository = firestoreRepository,
                onVerified = {
                    navController.navigateAndClear(
                        if (selectedRole == UserRole.Artist.name) Routes.ArtistHome else Routes.CustomerHome
                    )
                },
                onSignUp = { navController.navigate(Routes.SignUp) }
            )
        }
        composable(Routes.SignUp) {
            SignUpScreen(
                role = UserRole.valueOf(selectedRole),
                repository = firestoreRepository,
                onSignUpComplete = {
                    navController.navigateAndClear(
                        if (selectedRole == UserRole.Artist.name) Routes.ArtistHome else Routes.CustomerHome
                    )
                }
            )
        }
        composable(Routes.CustomerHome) {
            CustomerDashboard(
                artists = artists,
                dataSource = artistSource,
                favoriteArtistIds = favoriteArtistIds,
                onArtistClick = { artist -> navController.navigate(Routes.artistDetail(artist.id)) },
                onFavoriteToggle = { artist ->
                    favoriteArtistIds = favoriteArtistIds.toggleFavorite(artist.id)
                },
                onBookingsClick = { navController.navigate(Routes.Bookings) },
                onProfileClick = { navController.navigate(Routes.Profile) },
                onReviewsClick = { navController.navigate(Routes.Reviews) }
            )
        }
        composable(Routes.ArtistHome) {
            ArtistDashboard(
                repository = firestoreRepository,
                navController = navController,
                onGalleryClick = { navController.navigate(Routes.Gallery) },
                onBookingsClick = { navController.navigate(Routes.Bookings) },
                onProfileClick = { navController.navigate(Routes.Profile) },
                onReviewsClick = { navController.navigate(Routes.Reviews) },
                onEarningsClick = { navController.navigate(Routes.Earnings) },
                onHistoryClick = { navController.navigate(Routes.History) }
            )
        }
        composable(Routes.Earnings) {
            EarningsScreen(onBack = navController::popBackStack)
        }
        composable(Routes.History) {
            HistoryScreen(onBack = navController::popBackStack)
        }
        composable(
            route = "${Routes.ArtistDetail}/{artistId}",
            arguments = listOf(navArgument("artistId") { type = NavType.StringType })
        ) { backStackEntry ->
            val artistId = Uri.decode(backStackEntry.arguments?.getString("artistId").orEmpty())
            val artist = artists.firstOrNull { it.id == artistId }
            if (artist == null) {
                ArtistNotFoundScreen(artistId = artistId, onBack = navController::popBackStack)
            } else {
                ArtistDetailScreen(
                    artist = artist,
                    isFavorite = artist.id in favoriteArtistIds,
                    onBack = navController::popBackStack,
                    onFavoriteToggle = {
                        favoriteArtistIds = favoriteArtistIds.toggleFavorite(artist.id)
                    },
                    onBook = { navController.navigate(Routes.booking(artist.id)) }
                )
            }
        }
        composable(
            route = "${Routes.Booking}/{artistId}",
            arguments = listOf(navArgument("artistId") { type = NavType.StringType })
        ) { backStackEntry ->
            val artistId = Uri.decode(backStackEntry.arguments?.getString("artistId").orEmpty())
            val artist = artists.firstOrNull { it.id == artistId }
            if (artist == null) {
                ArtistNotFoundScreen(artistId = artistId, onBack = navController::popBackStack)
            } else {
                BookingScreen(
                    artist = artist,
                    repository = firestoreRepository,
                    onBookingSubmitted = { bookingId ->
                        customerBookingIds = (customerBookingIds + bookingId).distinct()
                    },
                    onBack = navController::popBackStack
                )
            }
        }
        composable(Routes.Bookings) {
            BookingsScreen(
                repository = firestoreRepository,
                navController = navController,
                role = UserRole.valueOf(selectedRole),
                customerBookingIds = customerBookingIds,
                onBack = navController::popBackStack
            )
        }
        composable(Routes.Gallery) {
            GalleryScreen(repository = firestoreRepository, onBack = navController::popBackStack)
        }
        composable(Routes.Profile) {
            ProfileScreen(
                repository = firestoreRepository,
                onBack = navController::popBackStack,
                onEditProfile = { navController.navigate(Routes.EditProfile) },
                onPrivacySecurity = { navController.navigate(Routes.PrivacySecurity) },
                onAppPreferences = { navController.navigate(Routes.AppPreferences) },
                onLanguage = { navController.navigate(Routes.Language) },
                onLogout = {
                    Log.d(TAG, "Auth: user tapped sign out")
                    firestoreRepository.signOut()
                    navController.navigateAndClear(Routes.Role)
                },
                role = UserRole.valueOf(selectedRole),
                favoriteArtistCount = favoriteArtistIds.size
            )
        }
        composable(Routes.EditProfile) {
            EditProfileScreen(
                repository = firestoreRepository,
                onBack = navController::popBackStack,
                role = UserRole.valueOf(selectedRole)
            )
        }
        composable(Routes.PrivacySecurity) {
            PrivacySecurityScreen(onBack = navController::popBackStack)
        }
        composable(Routes.AppPreferences) {
            AppPreferencesScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Language) {
            LanguageScreen(onBack = navController::popBackStack)
        }
        composable(
            route = "${Routes.Chat}/{bookingId}",
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookingId = Uri.decode(backStackEntry.arguments?.getString("bookingId").orEmpty())
            ChatScreen(
                bookingId = bookingId,
                repository = firestoreRepository,
                role = UserRole.valueOf(selectedRole),
                onBack = navController::popBackStack
            )
        }
        composable(Routes.Reviews) {
            ReviewsScreen(
                repository = firestoreRepository,
                role = UserRole.valueOf(selectedRole),
                customerBookingIds = customerBookingIds,
                onBack = navController::popBackStack
            )
        }
    }
}

private fun NavHostController.navigateAndClear(route: String) {
    navigate(route) {
        popUpTo(graph.id) { inclusive = true }
        launchSingleTop = true
    }
}

@Composable
private fun SplashScreen(
    repository: FirestoreRepository,
    onUnauthenticated: () -> Unit,
    onAuthenticated: (UserRole) -> Unit
) {
    LaunchedEffect(Unit) {
        delay(700)
        val uid = repository.getCurrentUserId()
        if (uid == null) {
            Log.d(TAG, "Splash: no persisted Firebase session")
            onUnauthenticated()
            return@LaunchedEffect
        }
        Log.d(TAG, "Splash: restored session uid=$uid, fetching role")
        val role = repository.awaitUserRole(uid)
        if (role != null) {
            onAuthenticated(role)
        } else {
            Log.w(TAG, "Splash: session present but users/$uid has no valid role — go to role selection")
            onUnauthenticated()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0F1623),
                        Color(0xFF1A2535)
                    )
                )
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 96.dp, start = 24.dp, end = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(134.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                TempleDrumLogo(modifier = Modifier.size(94.dp), dark = Color(0xFFC9A84C), accent = Color(0xFF9B3A6B))
            }
            Spacer(Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(1.dp)
                    .background(Color(0xFFC9A84C).copy(alpha = 0.7f))
            )
            Spacer(Modifier.height(18.dp))
            Text(
                "Kalavidara-Balaga",
                color = Color(0xFFC9A84C),
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                "ಕಲಾವಿದರ ಬಳಗ · FOLK ARTIST REGISTRY",
                color = Color(0xFF8A97AC),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun TempleDrumLogo(modifier: Modifier = Modifier, dark: Color, accent: Color) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = 4.dp.toPx()

        val temple = Path().apply {
            moveTo(w * 0.5f, h * 0.08f)
            lineTo(w * 0.18f, h * 0.36f)
            lineTo(w * 0.82f, h * 0.36f)
            close()
        }
        drawPath(temple, dark)
        drawRect(
            color = dark,
            topLeft = androidx.compose.ui.geometry.Offset(w * 0.25f, h * 0.38f),
            size = androidx.compose.ui.geometry.Size(w * 0.5f, h * 0.12f)
        )

        repeat(3) { index ->
            val x = w * (0.32f + index * 0.18f)
            drawLine(
                color = dark,
                start = androidx.compose.ui.geometry.Offset(x, h * 0.5f),
                end = androidx.compose.ui.geometry.Offset(x, h * 0.78f),
                strokeWidth = stroke,
                cap = StrokeCap.Round
            )
        }

        drawCircle(
            color = accent,
            center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.73f),
            radius = w * 0.24f,
            style = Stroke(width = stroke)
        )
        drawLine(
            color = accent,
            start = androidx.compose.ui.geometry.Offset(w * 0.28f, h * 0.68f),
            end = androidx.compose.ui.geometry.Offset(w * 0.72f, h * 0.78f),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = accent,
            start = androidx.compose.ui.geometry.Offset(w * 0.72f, h * 0.68f),
            end = androidx.compose.ui.geometry.Offset(w * 0.28f, h * 0.78f),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun RoleSelectionScreen(
    selectedRole: UserRole,
    onRoleSelected: (UserRole) -> Unit,
    onContinue: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.Transparent) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            TraditionalHeroBanner()
            Spacer(Modifier.height(20.dp))
            Text(
                "Kalavidara-Balaga",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFFC9A84C),
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "CHOOSE YOUR ROLE",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(28.dp))

            RoleCard(
                title = "I am an Artist/Vendor",
                subtitle = "Create your troupe profile and manage inquiries.",
                selected = selectedRole == UserRole.Artist,
                onClick = { onRoleSelected(UserRole.Artist) }
            )
            Spacer(Modifier.height(14.dp))
            RoleCard(
                title = "I am a Customer",
                subtitle = "Discover and book Karnataka folk artists.",
                selected = selectedRole == UserRole.Customer,
                onClick = { onRoleSelected(UserRole.Customer) }
            )
            Spacer(Modifier.height(28.dp))
            OutlinedButton(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth(),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF9B3A6B))
            ) { Text("Continue", color = Color(0xFFC9A84C)) }
        }
    }
}

@Composable
private fun RoleCard(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    val scale by animateFloatAsState(targetValue = if (selected) 1.03f else 1f, label = "roleScale")
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .then(
                if (selected) {
                    Modifier.border(2.dp, Color(0xFF1B3B5A), MaterialTheme.shapes.medium)
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)
    ) {
        Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(42.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(if (selected) Color(0xFFC9A84C) else Color(0xFFC9A84C).copy(alpha = 0.3f))
            )
            Spacer(Modifier.width(12.dp))
            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(34.dp), tint = Color(0xFFC9A84C))
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun EmailLoginScreen(
    role: UserRole,
    repository: FirestoreRepository,
    onVerified: () -> Unit,
    onSignUp: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val emailForAuth = normalizeEmail(email)
    val validEmail = android.util.Patterns.EMAIL_ADDRESS.matcher(emailForAuth).matches()
    val validPassword = password.length >= 6

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Email Login",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text("Signing in as ${role.label}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it; errorMessage = null },
            label = { Text("Email address", color = MaterialTheme.colorScheme.onSurfaceVariant) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            isError = (email.isNotEmpty() && !validEmail) || errorMessage != null,
            colors = appOutlinedTextFieldColors()
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it; errorMessage = null },
            label = { Text("Password", color = MaterialTheme.colorScheme.onSurfaceVariant) },
            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth(),
            isError = errorMessage != null,
            colors = appOutlinedTextFieldColors()
        )

        errorMessage?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                isLoading = true
                repository.login(emailForAuth, password,
                    onSuccess = {
                        isLoading = false
                        Log.d(TAG, "Nav: login success -> dashboard (role selection was ${role.name})")
                        onVerified()
                    },
                    onError = {
                        isLoading = false
                        errorMessage = it.message ?: "Login failed"
                    }
                )
            },
            enabled = validEmail && validPassword && !isLoading,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
            } else {
                Text("Sign In", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
        TextButton(
            onClick = onSignUp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Don't have an account? Sign Up", color = MaterialTheme.colorScheme.primary)
        }
        TextButton(
            onClick = { /* Handle forgot password */ },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Forgot Password?", color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun SignUpScreen(
    role: UserRole,
    repository: FirestoreRepository,
    onSignUpComplete: () -> Unit
) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val emailForAuth = normalizeEmail(email)
    val validEmail = android.util.Patterns.EMAIL_ADDRESS.matcher(emailForAuth).matches()
    val validPassword = password.length >= 6
    val validName = name.trim().isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Create Account",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text("Registering as ${role.label}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it; errorMessage = null },
            label = { Text("Full Name / Troupe Name", color = MaterialTheme.colorScheme.onSurfaceVariant) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = appOutlinedTextFieldColors()
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it; errorMessage = null },
            label = { Text("Email address", color = MaterialTheme.colorScheme.onSurfaceVariant) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            isError = email.isNotEmpty() && !validEmail,
            colors = appOutlinedTextFieldColors()
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it; errorMessage = null },
            label = { Text("Password (min 6 chars)", color = MaterialTheme.colorScheme.onSurfaceVariant) },
            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth(),
            colors = appOutlinedTextFieldColors()
        )

        errorMessage?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                isLoading = true
                repository.signUp(emailForAuth, password, name.trim(), role,
                    onSuccess = {
                        isLoading = false
                        Log.d(TAG, "Nav: sign-up success -> dashboard")
                        onSignUpComplete()
                    },
                    onError = {
                        isLoading = false
                        errorMessage = it.message ?: "Sign up failed"
                    }
                )
            },
            enabled = validEmail && validPassword && validName && !isLoading,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
            } else {
                Text("Sign Up", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}

@Composable
private fun CustomerDashboard(
    artists: List<Artist>,
    dataSource: String,
    favoriteArtistIds: List<String>,
    onArtistClick: (Artist) -> Unit,
    onFavoriteToggle: (Artist) -> Unit,
    onBookingsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onReviewsClick: () -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var selectedArt by rememberSaveable { mutableStateOf("All") }
    var selectedDistrict by rememberSaveable { mutableStateOf("All") }
    var discoveryMode by rememberSaveable { mutableStateOf(DiscoveryMode.Trending.name) }
    val selectedDiscoveryMode = DiscoveryMode.valueOf(discoveryMode)
    val districts = remember(artists) { listOf("All") + artists.map { it.district }.distinct().sorted() }
    val filtered = artists.filter {
        (selectedArt == "All" || it.artForm == selectedArt) &&
            (selectedDistrict == "All" || it.district == selectedDistrict) &&
            (query.isBlank() ||
                it.troupeName.contains(query, ignoreCase = true) ||
                it.district.contains(query, ignoreCase = true) ||
                it.artForm.contains(query, ignoreCase = true))
    }
    val discoveryArtists = remember(artists, discoveryMode) {
        selectedDiscoveryMode.pickArtists(artists)
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            MainBottomBar(
                selected = "Home",
                onHomeClick = {},
                onBookingsClick = onBookingsClick,
                onReviewsClick = onReviewsClick,
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFFC9A84C)) },
                    label = { Text("Search troupe, district or art form", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                    singleLine = true,
                    colors = appOutlinedTextFieldColors()
                )
                Spacer(Modifier.height(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ArtBadge("PROJECT 50")
                    Text("Kalavidara-Balaga", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text("Discover working folk troupes", style = MaterialTheme.typography.headlineMedium, color = Color(0xFFC9A84C))
                Text("Search by district and art type. Source: $dataSource", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item {
                Text("Art type", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(SampleData.artForms) { art ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .size(38.dp)
                                    .clickable { selectedArt = art }
                                    .border(1.dp, if (selectedArt == art) Color(0xFFC9A84C) else Color(0xFFC9A84C).copy(alpha = 0.2f), CircleShape)
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                    Text(
                                        art.take(1),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(art, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            item {
                Text("District", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(districts) { district ->
                        FilterChip(
                            selected = selectedDistrict == district,
                            onClick = { selectedDistrict = district },
                            label = { Text(district, color = MaterialTheme.colorScheme.onSurface) },
                            shape = MaterialTheme.shapes.small,
                            leadingIcon = if (selectedDistrict == district) {
                                { Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp)) }
                            } else null
                        )
                    }
                }
            }
            item {
                Text(
                    "${filtered.size} matching troupes",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            item {
                DiscoveryRail(
                    artists = discoveryArtists,
                    selectedMode = selectedDiscoveryMode,
                    onModeSelected = { discoveryMode = it.name },
                    onArtistClick = onArtistClick
                )
            }
            items(filtered) { artist ->
                ArtistListCard(
                    artist = artist,
                    isFavorite = artist.id in favoriteArtistIds,
                    onFavoriteToggle = { onFavoriteToggle(artist) },
                    onClick = { onArtistClick(artist) }
                )
            }
        }
    }
}

private enum class DiscoveryMode(val label: String) {
    Trending("Trending artists"),
    Nearby("Nearby"),
    TopRated("Top-rated");

    fun pickArtists(artists: List<Artist>): List<Artist> = when (this) {
        Trending -> artists.sortedWith(compareByDescending<Artist> { it.reviewCount }.thenByDescending { it.rating })
        Nearby -> artists.sortedWith(
            compareByDescending<Artist> { it.district.contains("Bengaluru", ignoreCase = true) }
                .thenByDescending { it.district.contains("Mysuru", ignoreCase = true) }
                .thenBy { it.district }
        )
        TopRated -> artists.sortedWith(compareByDescending<Artist> { it.rating }.thenByDescending { it.reviewCount })
    }.take(4)
}

@Composable
private fun TraditionalHeroBanner() {
    val pulse = rememberInfiniteTransition(label = "hero pulse")
    val scale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(animation = tween(4200), repeatMode = RepeatMode.Reverse),
        label = "image scale"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(196.dp)
            .clip(MaterialTheme.shapes.medium)
    ) {
        AsyncImage(
            model = CulturalImages.Dollu,
            contentDescription = "Traditional Karnataka folk performance",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(scaleX = scale, scaleY = scale)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF001D36).copy(alpha = 0.88f), Color(0xFF1B3B5A).copy(alpha = 0.28f), Color.Transparent)
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text("Employment marketplace for artists", color = Color.White.copy(alpha = 0.86f), fontSize = 13.sp)
            Text("Book living traditions", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 25.sp)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ArtBadge("District search")
                ArtBadge("Direct inquiry")
            }
        }
    }
}

@Composable
private fun DiscoveryRail(
    artists: List<Artist>,
    selectedMode: DiscoveryMode,
    onModeSelected: (DiscoveryMode) -> Unit,
    onArtistClick: (Artist) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            DiscoveryMode.values().forEach { mode ->
                FilterChip(
                    selected = selectedMode == mode,
                    onClick = { onModeSelected(mode) },
                    label = { Text(mode.label, color = MaterialTheme.colorScheme.onSurface) }
                )
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(artists) { artist ->
                ElevatedCard(
                    modifier = Modifier
                        .width(152.dp)
                        .clickable { onArtistClick(artist) },
                    shape = MaterialTheme.shapes.medium,
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)
                ) {
                    Box(modifier = Modifier.height(228.dp)) {
                        AsyncImage(
                            model = artist.imageUrl,
                            contentDescription = artist.troupeName,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .fillMaxWidth()
                                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.72f))))
                                .padding(10.dp)
                        ) {
                            Text(
                                artist.troupeName,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
        Text("${selectedMode.label}: tap a card to view and book", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun ArtistListCard(
    artist: Artist,
    isFavorite: Boolean,
    onFavoriteToggle: () -> Unit,
    onClick: () -> Unit
) {
    val favoriteScale by animateFloatAsState(
        targetValue = if (isFavorite) 1.16f else 1f,
        animationSpec = tween(250),
        label = "favorite scale"
    )
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            Box(
                Modifier
                    .width(6.dp)
                    .fillMaxHeight()
                    .background(
                        when {
                            artist.artForm.contains("Dollu", true) -> Color(0xFFC9A84C)
                            artist.artForm.contains("Pooja", true) -> Color(0xFF9B3A6B)
                            artist.artForm.contains("Goravara", true) -> Color(0xFF4CAF88)
                            else -> Color(0xFF8A97AC)
                        }
                    )
            )
            Column(Modifier.weight(1f).padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    artist.troupeName,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(artist.district, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(5) { index ->
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < artist.rating.toInt()) Color(0xFFFFB000) else Color(0xFFC9A84C).copy(alpha = 0.3f),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                    Text("${artist.rating} (${artist.reviewCount})", style = MaterialTheme.typography.labelMedium, color = Color(0xFFC9A84C))
                }
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = Color.Transparent,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFC9A84C).copy(alpha = 0.4f))
                ) {
                    Text(
                        artist.priceRange,
                        color = Color(0xFFC9A84C),
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onFavoriteToggle) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                            tint = if (isFavorite) Color(0xFF9B3A6B) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.graphicsLayer(scaleX = favoriteScale, scaleY = favoriteScale)
                        )
                    }
                    TextButton(onClick = onClick) {
                        Text("View details", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            Box(modifier = Modifier.width(122.dp).height(132.dp).padding(10.dp)) {
                AsyncImage(
                    model = artist.imageUrl,
                    contentDescription = artist.troupeName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().clip(MaterialTheme.shapes.small)
                )
            }
        }
    }
}

@Composable
private fun ArtBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(Color(0xFF1B3B5A).copy(alpha = 0.9f))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(text, color = Color.White, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun AvailabilityBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(Color(0xFF2E7D32).copy(alpha = 0.92f))
            .padding(horizontal = 9.dp, vertical = 5.dp)
    ) {
        Text(text, color = Color.White, style = MaterialTheme.typography.labelSmall, maxLines = 1)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ArtistDashboard(
    repository: FirestoreRepository,
    navController: NavController,
    onGalleryClick: () -> Unit,
    onBookingsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onReviewsClick: () -> Unit,
    onEarningsClick: () -> Unit,
    onHistoryClick: () -> Unit
) {
    var available by rememberSaveable { mutableStateOf(true) }
    val artist = SampleData.artists.first()
    var inquiries by remember { mutableStateOf(emptyList<ArtistInquiry>()) }

    DisposableEffect(repository, artist.id) {
        val registration = repository.listenBookingInquiries(
            artistId = null,
            onInquiries = {
                inquiries = it
            },
            onError = {
                inquiries = emptyList()
            }
        )

        onDispose { registration.remove() }
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            MainBottomBar(
                selected = "Home",
                onHomeClick = {},
                onBookingsClick = onBookingsClick,
                onReviewsClick = onReviewsClick,
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                ArtistHeroSection(artist = artist, available = available, onAvailabilityChange = { available = it })
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CircularDashboardButton(Icons.Default.Payments, "Earning", onEarningsClick, value = "₹56k")
                    CircularDashboardButton(Icons.Default.Star, "Rating", onReviewsClick, value = "4.9")
                    CircularDashboardButton(Icons.Default.EventAvailable, "Event", onBookingsClick, value = "6")
                    CircularDashboardButton(Icons.Default.History, "History", onHistoryClick, value = "Past")
                }
            }
            item {
                QuickActionGrid(
                    onGalleryClick = onGalleryClick,
                    onBookingsClick = onBookingsClick,
                    onProfileClick = onProfileClick,
                    onReviewsClick = onReviewsClick
                )
            }
            item {
                ArtistBusinessPanel(
                    onEarningsClick = onEarningsClick,
                    onUpcomingClick = onBookingsClick
                )
            }
            item {
                Text("Recent inquiries", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                if (inquiries.isEmpty()) {
                    EmptyInquiryCard()
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        inquiries.forEach { InquiryCard(inquiry = it, repository = repository, navController = navController) }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtistHeroSection(artist: Artist, available: Boolean, onAvailabilityChange: (Boolean) -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f))
    ) {
        Box {
            ArtistMotifOverlay(modifier = Modifier.matchParentSize())
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = artist.imageUrl,
                        contentDescription = artist.troupeName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(86.dp)
                            .clip(MaterialTheme.shapes.small)
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(artist.troupeName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${artist.artForm} - ${artist.district}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB000), modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("${artist.rating}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(8.dp))
                            VerifiedArtistChip()
                        }
                    }
                }
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = if (available) Color(0xFF1B7F3A).copy(alpha = 0.12f) else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(if (available) Color(0xFF1B7F3A) else Color(0xFFB33A21))
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            if (available) "Available for bookings" else "Not available for bookings",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(checked = available, onCheckedChange = onAvailabilityChange)
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtistMotifOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val motif = Color(0xFF1B3B5A).copy(alpha = 0.04f)
        val step = 42.dp.toPx()
        var x = -step
        while (x < size.width + step) {
            drawCircle(motif, radius = 10.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x, 18.dp.toPx()), style = Stroke(width = 1.dp.toPx()))
            x += step
        }
    }
}

@Composable
private fun VerifiedArtistChip() {
    Surface(shape = CircleShape, color = Color(0xFF2E7D32).copy(alpha = 0.13f)) {
        Row(Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(4.dp))
            Text("Verified Artist", color = Color(0xFF2E7D32), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun VisualStatCard(
    icon: ImageVector,
    label: String,
    value: String,
    detail: String,
    colors: List<Color>,
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier = modifier, shape = MaterialTheme.shapes.medium) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(126.dp)
                .background(Brush.verticalGradient(colors))
        ) {
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .size(58.dp)
                    .background(Color.White.copy(alpha = 0.12f), CircleShape)
            )
            Column(
                Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                Text(label.uppercase(), color = Color.White.copy(alpha = 0.84f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                Text(value, color = Color.White, style = MaterialTheme.typography.titleLarge)
                Text(detail, color = Color.White.copy(alpha = 0.82f), style = MaterialTheme.typography.bodySmall, maxLines = 1)
            }
        }
    }
}

@Composable
private fun QuickActionGrid(
    onGalleryClick: () -> Unit,
    onBookingsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onReviewsClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ArtistActionCard(Icons.Default.Person, Color(0xFFC9A84C), "Edit Profile", "Update troupe details", onProfileClick, Modifier.fillMaxWidth())
        ArtistActionCard(Icons.Default.Image, Color(0xFFC9A84C), "Gallery", "Upload performance photos", onGalleryClick, Modifier.fillMaxWidth())
        ArtistActionCard(Icons.Default.DateRange, Color(0xFFC9A84C), "Bookings", "Manage inquiries", onBookingsClick, Modifier.fillMaxWidth())
        ArtistActionCard(Icons.Default.Star, Color(0xFFC9A84C), "Reviews", "See customer feedback", onReviewsClick, Modifier.fillMaxWidth())
    }
}

@Composable
private fun ArtistActionCard(
    icon: ImageVector,
    accent: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier.height(74.dp).clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f))
    ) {
        Row(Modifier.fillMaxSize().padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ArtistBusinessPanel(onEarningsClick: () -> Unit, onUpcomingClick: () -> Unit) {
    var expanded by rememberSaveable { mutableStateOf(true) }
    val shimmer = rememberInfiniteTransition(label = "shimmer")
    val shimmerX by shimmer.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(animation = tween(1400), repeatMode = RepeatMode.Restart),
        label = "shimmerX"
    )
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Review analysis", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f), color = Color(0xFFC9A84C))
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = Color(0xFFC9A84C),
                    modifier = Modifier.graphicsLayer(rotationZ = if (expanded) 90f else 0f)
                )
            }
            AnimatedVisibility(expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        BusinessMiniCard(Icons.Default.Work, Color(0xFF2E7D32), "Earnings", "₹56,000", Modifier.weight(1f), onClick = onEarningsClick)
                        BusinessMiniCard(Icons.Default.DateRange, Color(0xFF1B3B5A), "Upcoming", "6 events", Modifier.weight(1f), onClick = onUpcomingClick)
                    }
                    ReviewLineGraph(
                        data = listOf(4.2f, 4.5f, 4.3f, 4.8f, 4.7f, 4.9f),
                        modifier = Modifier.fillMaxWidth().height(100.dp).padding(vertical = 8.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Profile strength", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            Text("80%", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Canvas(modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape)) {
                            drawRect(Color(0xFFC9A84C).copy(alpha = 0.15f))
                            drawRect(
                                brush = Brush.horizontalGradient(
                                    listOf(Color(0xFFC9A84C), Color(0xFFFFE2A0), Color(0xFFC9A84C)),
                                    startX = size.width * (shimmerX - 0.5f),
                                    endX = size.width * (shimmerX + 0.5f)
                                ),
                                size = androidx.compose.ui.geometry.Size(size.width * 0.8f, size.height)
                            )
                        }
                        Text("Add two more gallery photos to improve discovery.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewLineGraph(data: List<Float>, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val maxVal = 5f
        val points = data.size
        val path = Path()

        data.forEachIndexed { index, value ->
            val x = (width / (points - 1)) * index
            val y = height - (value / maxVal) * height
            if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }

        drawPath(
            path = path,
            color = Color(0xFFC9A84C),
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Draw points
        data.forEachIndexed { index, value ->
            val x = (width / (points - 1)) * index
            val y = height - (value / maxVal) * height
            drawCircle(Color(0xFFC9A84C), radius = 4.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x, y))
            drawCircle(Color.White, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x, y))
        }
    }
}

@Composable
private fun CircularDashboardButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    value: String? = null
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Surface(
            shape = CircleShape,
            color = Color(0xFF1B3B5A).copy(alpha = 0.15f),
            modifier = Modifier.size(64.dp),
            border = BorderStroke(1.dp, Color(0xFFC9A84C).copy(alpha = 0.3f))
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    icon,
                    contentDescription = label,
                    tint = Color(0xFFC9A84C),
                    modifier = Modifier.size(28.dp)
                )
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (value != null) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFC9A84C)
                )
            }
        }
    }
}

@Composable
private fun BusinessMiniCard(icon: ImageVector, accent: Color, title: String, value: String, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.small,
        color = accent.copy(alpha = 0.11f)
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = accent)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(title, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelMedium)
                Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun InquiryCard(
    inquiry: ArtistInquiry,
    repository: FirestoreRepository,
    navController: NavController
) {
    ManagedBookingCard(inquiry = inquiry, repository = repository, navController = navController, compact = true)
}

@Composable
private fun EmptyInquiryCard() {
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(Icons.Default.DateRange, MaterialTheme.colorScheme.secondary)
            Spacer(Modifier.width(12.dp))
            Column {
                Text("No customer inquiries yet", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Text(
                    "New bookings submitted from the customer dashboard will appear here automatically.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun StatusChip(status: String, color: Color) {
    Surface(shape = MaterialTheme.shapes.small, color = color) {
        Text(
            status,
            color = Color.White,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
private fun ManagedBookingCard(
    inquiry: ArtistInquiry,
    repository: FirestoreRepository,
    navController: NavController,
    compact: Boolean = false
) {
    val context = LocalContext.current
    var showMessageDialog by remember { mutableStateOf(false) }
    var message by rememberSaveable(inquiry.id) {
        mutableStateOf(inquiry.artistMessage.ifBlank { "We are available for your selected event date. Please share any timing or venue details." })
    }
    val displayStatus = inquiry.status.replaceFirstChar { it.uppercase() }
    val statusColor = statusColorFor(displayStatus)

    fun update(
        status: String? = null,
        artistAvailable: Boolean? = null,
        artistMessage: String? = null,
        successText: String
    ) {
        repository.updateBookingInquiry(
            inquiryId = inquiry.id,
            status = status,
            artistAvailable = artistAvailable,
            artistMessage = artistMessage,
            onSuccess = { Toast.makeText(context, successText, Toast.LENGTH_SHORT).show() },
            onError = { exception ->
                Toast.makeText(context, exception.localizedMessage ?: "Could not update inquiry", Toast.LENGTH_SHORT).show()
            }
        )
    }

    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(Modifier.width(6.dp).fillMaxHeight().background(statusColor))
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AccentIcon(Icons.Default.DateRange, statusColor)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(inquiry.title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                        Text(inquiry.artistName, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        Text("${inquiry.customer} - ${inquiry.location}", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                        Text("Event date: ${inquiry.date}", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                        Text("Inquiry received: ${inquiry.timestamp}", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelSmall)
                        inquiry.artistAvailable?.let { available ->
                            Text(
                                if (available) "Artist availability: Available" else "Artist availability: Not available",
                                color = if (available) Color(0xFF1B7F3A) else Color(0xFFB33A21),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    StatusChip(displayStatus, statusColor)
                }
                if (inquiry.artistMessage.isNotBlank()) {
                    Surface(shape = MaterialTheme.shapes.small, color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)) {
                        Text(
                            "Message: ${inquiry.artistMessage}",
                            modifier = Modifier.padding(10.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { update(status = "accepted", successText = "Inquiry accepted") },
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text("Accept")
                    }
                    OutlinedButton(
                        onClick = { update(status = "rejected", artistAvailable = false, successText = "Inquiry rejected") },
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text("Reject", color = MaterialTheme.colorScheme.primary)
                    }
                    OutlinedButton(
                        onClick = { update(status = "available", artistAvailable = true, successText = "Availability confirmed") },
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text("Available", color = MaterialTheme.colorScheme.primary)
                    }
                    TextButton(onClick = { navController.navigate(Routes.chat(inquiry.id)) }) {
                        Text("Message", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }

    if (showMessageDialog) {
        AlertDialog(
            onDismissRequest = { showMessageDialog = false },
            title = { Text("Message customer", color = MaterialTheme.colorScheme.onSurface) },
            text = {
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Availability message", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    colors = appOutlinedTextFieldColors()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        update(artistMessage = message, successText = "Message saved for customer")
                        showMessageDialog = false
                    },
                    enabled = message.isNotBlank()
                ) {
                    Text("Send", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showMessageDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

private fun statusColorFor(status: String): Color = when (status) {
    "Pending" -> Color(0xFF535F70)
    "Accepted", "Confirmed", "Available" -> Color(0xFF2E7D32)
    "Rejected" -> Color(0xFFB00020)
    else -> Color(0xFF1B3B5A)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun ArtistDetailScreen(
    artist: Artist,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onFavoriteToggle: () -> Unit,
    onBook: () -> Unit
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val scope = androidx.compose.runtime.rememberCoroutineScope()
    val sectionLabels = listOf("Overview", "Portfolio", "Pricing", "Equipment", "Reviews")
    val sectionAnchors = listOf(2, 3, 5, 4, 6)
    val activeSectionIndex = remember(listState.firstVisibleItemIndex) {
        sectionAnchors.indexOfLast { listState.firstVisibleItemIndex >= it }.coerceAtLeast(0)
    }
    val motion = rememberInfiniteTransition(label = "detail motion")
    val imageScale by motion.animateFloat(
        initialValue = 1f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(animation = tween(5200), repeatMode = RepeatMode.Reverse),
        label = "detail image scale"
    )
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        artist.troupeName,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color(0xFFC9A84C)) } },
                actions = {
                    IconButton(onClick = { shareArtist(context, artist) }) { Icon(Icons.Default.Share, contentDescription = "Share", tint = Color(0xFFC9A84C)) }
                    IconButton(
                        onClick = {
                            onFavoriteToggle()
                            Toast.makeText(
                                context,
                                if (isFavorite) "Removed from favorites" else "Added to favorites",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(onClick = { dialArtist(context, artist.phone) }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Call, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Call")
                }
                Button(
                    onClick = { whatsappArtist(context, artist.phone, artist.troupeName) },
                    modifier = Modifier.weight(1f),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                ) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("WhatsApp", maxLines = 1)
                }
            }
        },
        floatingActionButton = {
            Box(
                modifier = Modifier
                    .size(62.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF9B3A6B))
                    .border(1.dp, Color(0xFFC9A84C), CircleShape)
                    .clickable(onClick = onBook),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.DateRange, contentDescription = "Book This Troupe", tint = Color(0xFFC9A84C))
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Row(modifier = Modifier.fillMaxSize()) {
                SectionSidebar(
                    labels = sectionLabels,
                    activeIndex = activeSectionIndex,
                    onJump = { index -> scope.launch { listState.animateScrollToItem(sectionAnchors[index]) } },
                    modifier = Modifier.width(84.dp).padding(start = 8.dp, top = 16.dp)
                )
                LazyColumn(
                    state = listState,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(20.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp)
                                .clip(MaterialTheme.shapes.medium)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            AsyncImage(
                                model = artist.imageUrl,
                                contentDescription = artist.troupeName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer(scaleX = imageScale, scaleY = imageScale)
                            )
                            Box(
                                Modifier
                                    .fillMaxSize()
                                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f))))
                            )
                            Column(Modifier.padding(20.dp)) {
                                AvailabilityBadge(artist.availability)
                                Spacer(Modifier.height(10.dp))
                                Text(artist.artForm, color = Color.White.copy(alpha = 0.84f), style = MaterialTheme.typography.bodyMedium)
                                Text(artist.troupeName, color = Color.White, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                                Text("Lead contact: ${artist.phone}", color = Color.White.copy(alpha = 0.86f), style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            AssistChip(onClick = {}, label = { Text("★★★★☆ ${artist.rating}", style = MaterialTheme.typography.labelSmall) })
                            AssistChip(onClick = {}, label = { Text(artist.district, style = MaterialTheme.typography.labelSmall) })
                            AssistChip(onClick = {}, label = { Text("${artist.yearsActive} years", style = MaterialTheme.typography.labelSmall) })
                            AssistChip(onClick = {}, label = { Text("${artist.troupeSize} artists", style = MaterialTheme.typography.labelSmall) })
                        }
                    }
                    item {
                        SectionTitle("Overview")
                        Text(artist.bio, style = MaterialTheme.typography.bodyLarge, lineHeight = 26.sp)
                    }
                    item {
                        SectionTitle("Portfolio")
                        PortfolioReel(artist = artist)
                    }
                    item {
                        SectionTitle("Equipment")
                        ElevatedCard(
                            colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f))
                        ) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Ready for events", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                artist.equipment.forEach { equipment ->
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1B7F3A), modifier = Modifier.size(18.dp))
                                        Text(equipment)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        SectionTitle("Pricing")
                        PricingCard(artist = artist)
                    }
                    item {
                        SectionTitle("Reviews")
                        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("★★★★☆ 4.8", style = MaterialTheme.typography.titleMedium, color = Color(0xFFC9A84C))
                                Text("Verified event ratings from customer bookings.", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
            VerticalProgressDots(
                count = sectionLabels.size,
                activeIndex = activeSectionIndex,
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = 8.dp)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PortfolioReel(artist: Artist) {
    val allImages = artist.galleryImages + artist.imageUrl
    FlowRow(
        maxItemsInEachRow = 3,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        allImages.forEachIndexed { index, image ->
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.31f)
                    .height(if (index % 2 == 0) 122.dp else 156.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .border(1.dp, Color(0xFFC9A84C).copy(alpha = 0.25f), MaterialTheme.shapes.medium)
            ) {
                AsyncImage(
                    model = image,
                    contentDescription = "${artist.troupeName} portfolio",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun SectionSidebar(
    labels: List<String>,
    activeIndex: Int,
    onJump: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        labels.forEachIndexed { index, label ->
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = if (index == activeIndex) Color(0xFFC9A84C) else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.clickable { onJump(index) }
            )
        }
    }
}

@Composable
private fun VerticalProgressDots(count: Int, activeIndex: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(count) { index ->
            Box(
                modifier = Modifier
                    .size(if (index == activeIndex) 8.dp else 6.dp)
                    .clip(CircleShape)
                    .background(if (index == activeIndex) Color(0xFFC9A84C) else Color(0xFFC9A84C).copy(alpha = 0.25f))
            )
        }
    }
}

@Composable
private fun PricingCard(artist: Artist) {
    val startingPrice = artist.priceRange.substringBefore("-").trim()
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Starting from", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelLarge)
            Text(startingPrice, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            AssistChip(onClick = {}, label = { Text("Negotiable", style = MaterialTheme.typography.labelMedium) }, shape = CircleShape)
            Text("Final price depends on travel, duration, troupe size and event format.", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BookingScreen(
    artist: Artist,
    repository: FirestoreRepository,
    onBookingSubmitted: (String) -> Unit,
    onBack: () -> Unit
) {
    var inquiry by remember {
        mutableStateOf(BookingInquiry(customerName = "", eventDate = "", eventType = "", location = "", budget = ""))
    }
    var submitted by rememberSaveable { mutableStateOf(false) }
    var saving by rememberSaveable { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    var equipmentChoice by rememberSaveable { mutableStateOf(setOf<String>()) }

    SimpleTopScreen(title = "Booking inquiry", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Selected artist", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                    Text(artist.troupeName, fontWeight = FontWeight.Bold)
                    Text("${artist.artForm} - ${artist.district}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker = true },
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Event date", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            inquiry.eventDate.ifBlank { "Pick event date" },
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                    Icon(Icons.Default.DateRange, contentDescription = "Pick event date", tint = Color(0xFFC9A84C))
                }
            }
            BookingField(
                value = inquiry.customerName,
                label = "Customer or organizer name",
                onValueChange = { inquiry = inquiry.copy(customerName = it) }
            )
            BookingField(value = inquiry.eventType, label = "Event type", onValueChange = { inquiry = inquiry.copy(eventType = it) })
            BookingField(value = inquiry.location, label = "Event location", onValueChange = { inquiry = inquiry.copy(location = it) })
            BookingField(value = inquiry.budget, label = "Budget range", onValueChange = { inquiry = inquiry.copy(budget = it) })
            Text("Equipment requirements", style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Sound System", "Stage Lights", "Mics", "Travel").forEach { tag ->
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (tag in equipmentChoice) Color(0xFFC9A84C) else Color(0xFFC9A84C).copy(alpha = 0.25f)
                        ),
                        modifier = Modifier.clickable {
                            equipmentChoice = if (tag in equipmentChoice) equipmentChoice - tag else equipmentChoice + tag
                        }
                    ) {
                        Text(
                            tag.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            color = if (tag in equipmentChoice) Color(0xFFC9A84C) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Button(
                onClick = {
                    saving = true
                    errorMessage = null
                    repository.submitBooking(
                        artist = artist,
                        inquiry = inquiry,
                        onSuccess = { bookingId ->
                            saving = false
                            submitted = true
                            onBookingSubmitted(bookingId)
                        },
                        onError = { exception ->
                            saving = false
                            errorMessage = exception.localizedMessage ?: "Unable to save booking inquiry."
                        }
                    )
                },
                enabled = !saving && inquiry.customerName.isNotBlank() && inquiry.eventDate.isNotBlank() && inquiry.eventType.isNotBlank() && inquiry.location.isNotBlank(),
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC9A84C),
                    contentColor = Color(0xFF0F1623)
                )
            ) { Text(if (saving) "Saving..." else "Submit inquiry") }
            AnimatedVisibility(submitted) {
                ElevatedCard {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Booking inquiry submitted", fontWeight = FontWeight.Bold)
                        Text(
                            "Your request for ${artist.troupeName} has been saved",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            errorMessage?.let { message ->
                ElevatedCard {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Could not save inquiry", fontWeight = FontWeight.Bold)
                        Text(message, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            inquiry = inquiry.copy(eventDate = formatEventDate(millis))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

private fun formatEventDate(millis: Long): String {
    return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(millis))
}

private fun formatInquiryTimestamp(date: Date): String {
    return SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()).format(date)
}

@Composable
private fun ArtistNotFoundScreen(artistId: String, onBack: () -> Unit) {
    SimpleTopScreen(title = "Artist not found", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Artist could not be loaded", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                "No artist was found for ID: $artistId. Please go back and select the artist again.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Back")
            }
        }
    }
}

@Composable
private fun BookingsScreen(
    repository: FirestoreRepository,
    navController: NavController,
    role: UserRole,
    customerBookingIds: List<String>,
    onBack: () -> Unit
) {
    var bookings by remember { mutableStateOf(emptyList<ArtistInquiry>()) }
    var selectedTab by remember { mutableIntStateOf(0) }

    DisposableEffect(repository) {
        val registration = repository.listenBookingInquiries(
            artistId = null,
            onInquiries = { bookings = it },
            onError = { bookings = emptyList() }
        )
        onDispose { registration.remove() }
    }

    SimpleTopScreen(title = "Events & Bookings", onBack = onBack) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = Color(0xFFC9A84C),
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = Color(0xFFC9A84C),
                        height = 3.dp
                    )
                }
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Booked", fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal) }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Completed", fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal) }
                )
            }

            val visibleBookings = if (role == UserRole.Customer) {
                bookings.filter { it.id in customerBookingIds }
            } else {
                bookings
            }

            val filteredBookings = when (selectedTab) {
                0 -> visibleBookings.filter { it.status.equals("accepted", true) || it.status.equals("pending", true) }
                else -> visibleBookings.filter { it.status.equals("completed", true) || it.status.equals("rejected", true) }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (filteredBookings.isEmpty()) {
                    item {
                        Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                            Text("No events found", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                } else {
                    items(filteredBookings) { booking ->
                        if (role == UserRole.Artist) {
                            BookingActivityCard(booking = booking, repository = repository, navController = navController)
                        } else {
                            CustomerBookingActivityCard(booking = booking, navController = navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookingActivityCard(
    booking: ArtistInquiry,
    repository: FirestoreRepository,
    navController: NavController
) {
    ManagedBookingCard(inquiry = booking, repository = repository, navController = navController)
}

@Composable
private fun CustomerBookingActivityCard(booking: ArtistInquiry, navController: NavController) {
    val displayStatus = booking.status.replaceFirstChar { it.uppercase() }
    val statusColor = statusColorFor(displayStatus)

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(statusColor))
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                AccentIcon(Icons.Default.DateRange, statusColor)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(booking.artistName, fontWeight = FontWeight.Bold)
                    Text(booking.title, color = MaterialTheme.colorScheme.primary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("Event date: ${booking.date}", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("Location: ${booking.location}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                    booking.artistAvailable?.let { available ->
                        Text(
                            if (available) "Artist marked available" else "Artist marked unavailable",
                            color = if (available) Color(0xFF1B7F3A) else Color(0xFFB33A21),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (booking.artistMessage.isNotBlank()) {
                        Text("Artist message: ${booking.artistMessage}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                    }
                    TextButton(
                        onClick = { navController.navigate(Routes.chat(booking.id)) },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Chat with Artist")
                    }
                }
                StatusChip(displayStatus, statusColor)
            }
        }
    }
}

@Composable
private fun EmptyCustomerBookingCard() {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(Icons.Default.Search, Color(0xFF176B87))
            Spacer(Modifier.width(12.dp))
            Column {
                Text("No booking requests yet", fontWeight = FontWeight.Bold)
                Text(
                    "Book an artist from the customer dashboard and your request status will appear here.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun ProfileScreen(
    repository: FirestoreRepository,
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onPrivacySecurity: () -> Unit,
    onAppPreferences: () -> Unit,
    onLanguage: () -> Unit,
    onLogout: () -> Unit,
    role: UserRole,
    favoriteArtistCount: Int
) {
    var artistData by remember { mutableStateOf<Artist?>(null) }
    
    LaunchedEffect(role) {
        if (role == UserRole.Artist) {
            // For demo, we use a fixed ID. In a real app, this would be the logged-in user's ID.
            repository.getArtist("dollu-shakti", { artistData = it }, {})
        }
    }

    SimpleTopScreen(title = "Account", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ProfileHeader(
                name = artistData?.troupeName ?: "Demo User",
                role = role,
                totalBookings = if (role == UserRole.Artist) 12 else 7,
                favoriteArtistCount = favoriteArtistCount
            )
            ElevatedCard(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("ACCOUNT", color = Color(0xFFC9A84C), style = MaterialTheme.typography.titleMedium)
                    AccountRow(Icons.Default.AccountCircle, Color(0xFFC9A84C), "Edit Profile", "Name, phone number and district", onEditProfile)
                    AccountRow(Icons.Default.Security, Color(0xFF4CAF88), "Privacy & Security", "Login, permissions and account safety", onPrivacySecurity)
                }
            }
            ElevatedCard(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("PREFERENCES", color = Color(0xFFC9A84C), style = MaterialTheme.typography.titleMedium)
                    AccountRow(Icons.Default.Palette, Color(0xFF9B3A6B), "App Preferences", "Notifications and display settings", onAppPreferences)
                    AccountRow(Icons.Default.Translate, Color(0xFFC9A84C), "Language", "English (App)", onLanguage)
                }
            }
            ElevatedCard(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("SUPPORT", color = Color(0xFFC9A84C), style = MaterialTheme.typography.titleMedium)
                    AccountRow(Icons.Default.Help, Color(0xFF9B3A6B), "Help & Support", "Booking help, artist onboarding and contact support", {})
                    AccountRow(Icons.Default.Book, Color(0xFF4CAF88), "About Karnataka Arts", "Learn about folk forms, troupes and cultural traditions", {})
                    AccountRow(Icons.Default.Lock, Color(0xFF9B3A6B), "Terms & Privacy", "Platform rules, privacy policy and data safety", onPrivacySecurity)
                }
            }
            SettingsInfoCard(
                icon = Icons.Default.Info,
                accent = MaterialTheme.colorScheme.tertiary,
                title = "App Version",
                subtitle = "Kalavidara-Balaga 1.0.0"
            )

            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Text("Sign out")
            }
        }
    }
}

@Composable
private fun EditProfileScreen(repository: FirestoreRepository, onBack: () -> Unit, role: UserRole) {
    var name by rememberSaveable { mutableStateOf("Demo User") }
    var phone by rememberSaveable { mutableStateOf("9876543210") }
    var district by rememberSaveable { mutableStateOf("Bengaluru") }
    var artForm by rememberSaveable { mutableStateOf("Dollu Kunitha") }
    var bio by rememberSaveable { mutableStateOf("") }
    var artistData by remember { mutableStateOf<Artist?>(null) }
    var saved by rememberSaveable { mutableStateOf(false) }
    var loading by remember { mutableStateOf(role == UserRole.Artist) }

    LaunchedEffect(role) {
        if (role == UserRole.Artist) {
            repository.getArtist("dollu-shakti", {
                it?.let {
                    artistData = it
                    name = it.troupeName
                    phone = it.phone
                    district = it.district
                    artForm = it.artForm
                    bio = it.bio
                }
                loading = false
            }, { loading = false })
        }
    }

    SimpleTopScreen(title = "Edit Profile", onBack = onBack) { innerPadding ->
        if (loading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                LinearProgressIndicator(color = Color(0xFFC9A84C))
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(role.label, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedTextField(
                    if (role == UserRole.Artist) artForm else name,
                    { if (role == UserRole.Artist) artForm = it else name = it },
                    label = { Text(if (role == UserRole.Artist) "Art Form" else "Name", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = appOutlinedTextFieldColors()
                )
                OutlinedTextField(
                    phone,
                    { phone = it.filter(Char::isDigit).take(10) },
                    label = { Text("Phone number", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                    prefix = { Text("+91 ", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    colors = appOutlinedTextFieldColors()
                )
                OutlinedTextField(
                    district,
                    { district = it },
                    label = { Text("District", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = appOutlinedTextFieldColors()
                )
                if (role == UserRole.Artist) {
                    OutlinedTextField(
                        name,
                        { name = it },
                        label = { Text("Troupe name", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = appOutlinedTextFieldColors()
                    )
                    OutlinedTextField(
                        bio,
                        { bio = it },
                        label = { Text("Bio", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        colors = appOutlinedTextFieldColors()
                    )
                }
                Button(
                    onClick = {
                        if (role == UserRole.Artist) {
                            val updatedArtist = artistData?.copy(
                                troupeName = name,
                                phone = phone,
                                district = district,
                                artForm = artForm,
                                bio = bio
                            ) ?: Artist(
                                id = "dollu-shakti", // For demo
                                troupeName = name,
                                phone = phone,
                                district = district,
                                artForm = artForm,
                                bio = bio,
                                yearsActive = 0,
                                troupeSize = 0,
                                rating = 0.0,
                                reviewCount = 0,
                                priceRange = "",
                                equipment = emptyList(),
                                gallery = emptyList(),
                                imageUrl = defaultImageForArtForm(artForm),
                                galleryImages = defaultGalleryForArtForm(artForm),
                                availability = "Available"
                            )
                            repository.saveArtistProfile(updatedArtist, { saved = true }, {})
                        } else {
                            saved = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color(0xFFC9A84C))
                ) {
                    Text("Save changes", color = Color(0xFF0F1623))
                }
                AnimatedVisibility(saved) {
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            "Profile updated successfully.",
                            Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PrivacySecurityScreen(onBack: () -> Unit) {
    SimpleTopScreen(title = "Privacy & Security", onBack = onBack) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { SettingsInfoCard(Icons.Default.Security, MaterialTheme.colorScheme.primary, "Email Login", "Secure email-based authentication is active.") }
            item { SettingsInfoCard(Icons.Default.Verified, MaterialTheme.colorScheme.secondary, "Profile Visibility", "Artists are visible in search after profile approval.") }
            item { SettingsInfoCard(Icons.Default.Call, MaterialTheme.colorScheme.primary, "Contact Sharing", "Phone and WhatsApp actions open only when the user taps them.") }
            item { SettingsInfoCard(Icons.Default.Lock, MaterialTheme.colorScheme.tertiary, "Data Safety", "No real user data is uploaded in this demo build.") }
        }
    }
}

@Composable
private fun AppPreferencesScreen(onBack: () -> Unit) {
    var notifications by rememberSaveable { mutableStateOf("Enabled") }
    var theme by rememberSaveable { mutableStateOf("System default") }

    SimpleTopScreen(title = "App Preferences", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SettingsChoiceCard(Icons.Default.Notifications, MaterialTheme.colorScheme.primary, "Notifications", notifications) {
                notifications = if (notifications == "Enabled") "Muted" else "Enabled"
            }
            SettingsChoiceCard(Icons.Default.Palette, MaterialTheme.colorScheme.secondary, "Theme", theme) {
                theme = if (theme == "System default") "Light" else "System default"
            }
            SettingsInfoCard(Icons.Default.DateRange, MaterialTheme.colorScheme.primary, "Booking Reminders", "Reminder alerts are shown for upcoming confirmed bookings.")
        }
    }
}

@Composable
private fun LanguageScreen(onBack: () -> Unit) {
    var language by rememberSaveable { mutableStateOf("English (App)") }

    SimpleTopScreen(title = "Language", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SettingsChoiceCard(Icons.Default.Translate, MaterialTheme.colorScheme.primary, "English", if (language == "English (App)") "Selected" else "Tap to select") {
                language = "English (App)"
            }
            SettingsChoiceCard(Icons.Default.Translate, MaterialTheme.colorScheme.secondary, "Kannada", if (language == "Kannada") "Coming soon" else "Coming soon") {
                language = "Kannada"
            }
            Text("Current language: $language", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ProfileHeader(name: String, role: UserRole, totalBookings: Int, favoriteArtistCount: Int) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f))
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .border(2.dp, Color(0xFFC9A84C), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(name.take(2).uppercase(), style = MaterialTheme.typography.titleLarge, color = Color(0xFFC9A84C))
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF9B3A6B))
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text(role.label, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                MiniProfileStat("Bookings", totalBookings.toString(), Modifier.weight(1f))
                MiniProfileStat("Favorites", favoriteArtistCount.toString(), Modifier.weight(1f))
                MiniProfileStat("Verified", "Yes", Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun MiniProfileStat(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.46f)
    ) {
        Column(Modifier.padding(horizontal = 10.dp, vertical = 9.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontWeight = FontWeight.Bold, maxLines = 1, color = MaterialTheme.colorScheme.onSurface)
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp, maxLines = 1)
        }
    }
}

@Composable
private fun AccentIcon(icon: ImageVector, accent: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(42.dp)
            .clip(MaterialTheme.shapes.small)
            .background(accent.copy(alpha = 0.14f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = accent)
    }
}

@Composable
private fun SettingsInfoCard(icon: ImageVector, accent: Color, title: String, subtitle: String) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun SettingsChoiceCard(icon: ImageVector, accent: Color, title: String, value: String, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun AccountRow(icon: ImageVector, accent: Color, title: String, subtitle: String, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ChatScreen(
    bookingId: String,
    repository: FirestoreRepository,
    role: UserRole,
    onBack: () -> Unit
) {
    var messages by remember { mutableStateOf(emptyList<ChatMessage>()) }
    var text by remember { mutableStateOf("") }
    val currentUserId = if (role == UserRole.Artist) "dollu-shakti" else "customer-demo"
    val senderName = if (role == UserRole.Artist) "Sri Shakti Dollu Troupe" else "Customer"
    val scrollState = rememberLazyListState()

    DisposableEffect(bookingId) {
        val registration = repository.listenMessages(
            bookingId = bookingId,
            currentUserId = currentUserId,
            onMessages = { messages = it },
            onError = {}
        )
        onDispose { registration.remove() }
    }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            scrollState.animateScrollToItem(messages.size - 1)
        }
    }

    SimpleTopScreen(title = "Chat", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                state = scrollState,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { msg ->
                    ChatMessageBubble(msg)
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                tonalElevation = 2.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .padding(8.dp)
                        .navigationBarsPadding(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = text,
                        onValueChange = { text = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Type a message...", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        maxLines = 3,
                        shape = CircleShape,
                        colors = appOutlinedTextFieldColors()
                    )
                    Spacer(Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (text.isNotBlank()) {
                                repository.sendMessage(
                                    bookingId = bookingId,
                                    senderId = currentUserId,
                                    senderName = senderName,
                                    text = text,
                                    onSuccess = { text = "" },
                                    onError = {}
                                )
                            }
                        },
                        enabled = text.isNotBlank()
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronRight, // Should ideally be a Send icon
                            contentDescription = "Send",
                            tint = Color(0xFFC9A84C)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatMessageBubble(message: ChatMessage) {
    val alignment = if (message.isFromMe) Alignment.CenterEnd else Alignment.CenterStart
    val color = if (message.isFromMe) Color(0xFF1B3B5A) else MaterialTheme.colorScheme.surfaceVariant
    val textColor = if (message.isFromMe) Color.White else MaterialTheme.colorScheme.onSurfaceVariant

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (message.isFromMe) 16.dp else 0.dp,
                        bottomEnd = if (message.isFromMe) 0.dp else 16.dp
                    )
                )
                .background(color)
                .padding(12.dp)
        ) {
            if (!message.isFromMe) {
                Text(
                    message.senderName,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFC9A84C),
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
            }
            Text(message.text, color = textColor)
            Text(
                SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(message.timestamp)),
                modifier = Modifier.align(Alignment.End),
                style = MaterialTheme.typography.labelSmall,
                color = textColor.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
private fun GalleryScreen(repository: FirestoreRepository, onBack: () -> Unit) {
    val context = LocalContext.current
    val artistId = "dollu-shakti" // Demo ID
    var artistData by remember { mutableStateOf<Artist?>(null) }
    var uploading by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            uri?.let {
                uploading = true
                repository.uploadGalleryImage(
                    artistId = artistId,
                    imageUri = it,
                    onSuccess = {
                        uploading = false
                        Toast.makeText(context, "Image uploaded successfully", Toast.LENGTH_SHORT).show()
                    },
                    onError = { e ->
                        uploading = false
                        Toast.makeText(context, "Upload failed: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    )

    LaunchedEffect(Unit) {
        repository.listenArtists({ artists ->
            artistData = artists.find { it.id == artistId }
        }, {})
    }

    val galleryImages = artistData?.galleryImages ?: emptyList()

    SimpleTopScreen(title = "My Gallery", onBack = onBack) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            if (uploading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFC9A84C)
                )
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clip(MaterialTheme.shapes.small)
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .clickable {
                                launcher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add photo")
                    }
                }
                items(galleryImages) { image ->
                    AsyncImage(
                        model = image,
                        contentDescription = "Portfolio image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clip(MaterialTheme.shapes.small)
                    )
                }
            }
        }
    }
}

@Composable
private fun ReviewsScreen(
    repository: FirestoreRepository,
    role: UserRole,
    customerBookingIds: List<String>,
    onBack: () -> Unit
) {
    val reviews = listOf(
        CustomerReview(
            customerName = "Priya S.",
            bookingType = "Wedding Booking",
            reviewDate = "May 2, 2026",
            rating = 5,
            comment = "Excellent wedding performance."
        ),
        CustomerReview(
            customerName = "Arjun M.",
            bookingType = "Corporate Cultural Show",
            reviewDate = "Apr 18, 2026",
            rating = 5,
            comment = "Beautiful traditional costumes and strong stage presence."
        ),
        CustomerReview(
            customerName = "Meera K.",
            bookingType = "Temple Festival Booking",
            reviewDate = "Mar 30, 2026",
            rating = 4,
            comment = "The audience loved the performance and the team arrived on time."
        )
    )
    var bookings by remember { mutableStateOf(emptyList<ArtistInquiry>()) }

    DisposableEffect(repository) {
        val registration = repository.listenBookingInquiries(
            artistId = null,
            onInquiries = { bookings = it },
            onError = { bookings = emptyList() }
        )

        onDispose { registration.remove() }
    }

    val customerBookings = bookings.filter { it.id in customerBookingIds }
    val reviewableBookings = customerBookings.filter {
        it.status.equals("accepted", ignoreCase = true) ||
            it.status.equals("confirmed", ignoreCase = true) ||
            it.status.equals("completed", ignoreCase = true) ||
            it.status.equals("available", ignoreCase = true)
    }

    SimpleTopScreen(title = "Reviews", onBack = onBack) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (role == UserRole.Artist) {
                item {
                    Text("4.8", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                    Text("Customer feedback for your verified bookings", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                items(reviews) { review ->
                    ReviewCard(review = review)
                }
            } else {
                item {
                    Text("My reviews", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Review artists after they accept or complete your booking.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                if (customerBookings.isEmpty()) {
                    item { EmptyCustomerReviewCard() }
                } else {
                    if (reviewableBookings.isEmpty()) {
                        item {
                            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    AccentIcon(Icons.Default.Star, Color(0xFFFFB000))
                                    Spacer(Modifier.width(12.dp))
                                    Column {
                                        Text("No reviews ready yet", fontWeight = FontWeight.Bold)
                                        Text(
                                            "Your booking requests are waiting for artist confirmation.",
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                    items(reviewableBookings) { booking ->
                        CustomerReviewPromptCard(booking)
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomerReviewPromptCard(booking: ArtistInquiry) {
    val displayStatus = booking.status.replaceFirstChar { it.uppercase() }
    val statusColor = statusColorFor(displayStatus)

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AccentIcon(Icons.Default.Star, Color(0xFFFFB000))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(booking.artistName, fontWeight = FontWeight.Bold)
                    Text("${booking.title} - ${booking.date}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                }
                StatusChip(displayStatus, statusColor)
            }
            Row {
                repeat(5) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB000), modifier = Modifier.size(22.dp))
                }
            }
            OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                Text("Write review")
            }
        }
    }
}

@Composable
private fun EmptyCustomerReviewCard() {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(Icons.Default.Search, MaterialTheme.colorScheme.secondary)
            Spacer(Modifier.width(12.dp))
            Column {
                Text("No customer reviews yet", fontWeight = FontWeight.Bold)
                Text(
                    "Book an artist first. Review options will appear after the artist responds.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun ReviewCard(review: CustomerReview) {
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(5) { index ->
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = if (index < review.rating) Color(0xFFFFB000) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                Text(review.reviewDate, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelSmall)
            }
            Text("\"${review.comment}\"", style = MaterialTheme.typography.bodyLarge, fontStyle = FontStyle.Italic)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.padding(8.dp).size(24.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(review.customerName, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Verified ${review.bookingType}", color = Color(0xFF2E7D32), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SimpleTopScreen(title: String, onBack: () -> Unit, content: @Composable (PaddingValues) -> Unit) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        title,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color(0xFFC9A84C)) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        content = content
    )
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFFC9A84C))
}

@Composable
private fun BookingField(value: String, label: String, onValueChange: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
        Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
            colors = appOutlinedTextFieldColors()
        )
    }
}

@Composable
private fun GalleryTile(label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp)) {
            Icon(Icons.Default.Image, contentDescription = null, tint = Color.White)
            Text(label, color = Color.White, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun MainBottomBar(
    selected: String,
    onHomeClick: () -> Unit,
    onBookingsClick: () -> Unit,
    onReviewsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 14.dp, vertical = 10.dp),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp
        ) {
            FloatingNavItem(
                selected = selected == "Home",
                onClick = onHomeClick,
                icon = Icons.Default.Search,
                label = "Home"
            )
            FloatingNavItem(
                selected = selected == "Bookings",
                onClick = onBookingsClick,
                icon = Icons.Default.DateRange,
                label = "Bookings"
            )
            FloatingNavItem(
                selected = selected == "Reviews",
                onClick = onReviewsClick,
                icon = Icons.Default.Star,
                label = "Reviews"
            )
            FloatingNavItem(
                selected = selected == "Profile",
                onClick = onProfileClick,
                icon = Icons.Default.Person,
                label = "Profile"
            )
        }
    }
}

@Composable
private fun androidx.compose.foundation.layout.RowScope.FloatingNavItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector,
    label: String
) {
    val scale by animateFloatAsState(if (selected) 1.08f else 1f, label = "navScale")
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)
            )
        },
        label = { Text(label, maxLines = 1) },
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color(0xFFC9A84C),
            selectedTextColor = Color(0xFFC9A84C),
            indicatorColor = Color(0xFFC9A84C).copy(alpha = 0.15f),
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    )
}

private fun dialArtist(context: Context, phone: String) {
    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+91$phone")))
}

@Composable
private fun EarningsScreen(onBack: () -> Unit) {
    val transactions = listOf(
        "Wedding Performance" to 15000,
        "Temple Festival" to 10000,
        "Corporate Event" to 12000,
        "Cultural Fair" to 8000,
        "Private Celebration" to 6000,
        "Community Meet" to 5000
    )
    val total = transactions.sumOf { it.second }

    SimpleTopScreen(title = "Earnings", onBack = onBack) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFF1B3B5A))
                ) {
                    Column(
                        Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Total Earnings", color = Color.White.copy(alpha = 0.7f), style = MaterialTheme.typography.bodyLarge)
                        Text("₹$total", color = Color(0xFFC9A84C), style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Bold)
                        Text("from 6 events", color = Color.White.copy(alpha = 0.5f), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                Text("Recent Transactions", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }

            items(transactions) { (title, amount) ->
                TransactionItem(title = title, amount = amount)
            }
        }
    }
}

@Composable
private fun TransactionItem(title: String, amount: Int) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, Color(0xFFC9A84C).copy(alpha = 0.1f))
    ) {
        Row(
            Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Text("Completed", style = MaterialTheme.typography.bodySmall, color = Color(0xFF1B7F3A))
            }
            Text("₹$amount", style = MaterialTheme.typography.titleMedium, color = Color(0xFFC9A84C), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun HistoryScreen(onBack: () -> Unit) {
    val pastEvents = listOf(
        "Mysuru Dasara Procession" to "Oct 2025",
        "Bengaluru Folk Festival" to "Dec 2025",
        "Udupi Krishna Temple Event" to "Jan 2026",
        "Hampi Utsav Performance" to "Feb 2026",
        "Corporate Annual Meet" to "Mar 2026",
        "Dharwad Sahitya Sambhrama" to "Apr 2026"
    )

    SimpleTopScreen(title = "Performance History", onBack = onBack) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Past 6 Events", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
            }

            items(pastEvents) { (event, date) ->
                HistoryEventCard(event = event, date = date)
            }
        }
    }
}

@Composable
private fun HistoryEventCard(event: String, date: String) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = Color(0xFF1B3B5A).copy(alpha = 0.1f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.History, contentDescription = null, tint = Color(0xFF1B3B5A))
                }
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(event, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(date, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

private fun whatsappArtist(context: Context, phone: String, troupeName: String) {
    val message = URLEncoder.encode(
        "Hi, I am interested in booking $troupeName through Kalavidara-Balaga.",
        StandardCharsets.UTF_8.toString()
    )
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/91$phone?text=$message")))
}

private fun shareArtist(context: Context, artist: Artist) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, "Check out ${artist.troupeName} on Kalavidara-Balaga.")
    }
    context.startActivity(Intent.createChooser(intent, "Share profile"))
}
