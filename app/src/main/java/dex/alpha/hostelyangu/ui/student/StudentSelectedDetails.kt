package dex.alpha.hostelyangu.ui.student


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.lifecycle.lifecycleScope
import dex.alpha.hostelyangu.R
import dex.alpha.hostelyangu.db.BookingDetails
import dex.alpha.hostelyangu.db.BookingDetailsDao
import dex.alpha.hostelyangu.db.BookingDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

import android.content.Intent
import androidx.activity.compose.setContent
import dex.alpha.hostelyangu.ui.student.StudentSelectedDetailsScreen
import dex.alpha.hostelyangu.ui.GlobalLogin

class StudentSelectedDetails : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bookingState = BookingState(
            roomType = intent.getStringExtra("roomType") ?: "",
            seater = intent.getStringExtra("seater") ?: "",
            gender = intent.getStringExtra("gender") ?: "",
            name = intent.getStringExtra("name") ?: "",
            email = intent.getStringExtra("email") ?: "",
            regNo = intent.getStringExtra("reg") ?: "",
            hostel = intent.getStringExtra("hostel") ?: "",
            room = intent.getStringExtra("room") ?: "",
            bed = intent.getStringExtra("bed") ?: ""
        )

        val db = Room.databaseBuilder(
            applicationContext,
            BookingDatabase::class.java,
            "booking-database"
        ).build()

        // Insert into DB
        val bookingDetails = BookingDetails(
            registrationNumber = bookingState.regNo,
            roomType = bookingState.roomType,
            seater = bookingState.seater,
            gender = bookingState.gender,
            nameOfStudent = bookingState.name,
            emailOfStudent = bookingState.email,
            hostel = bookingState.hostel,
            room = bookingState.room,
            bed = bookingState.bed
        )

        lifecycleScope.launch(Dispatchers.IO) {
            db.bookingDetailsDao().insertBookingDetails(bookingDetails)
        }

        setContent {
            StudentSelectedDetailsScreen(
                state = bookingState,
                onDeleteClick = {
                    lifecycleScope.launch(Dispatchers.IO) {
                        db.bookingDetailsDao().deleteAllBookingDetails()
                    }
                    // Return to login or dashboard
                    startActivity(Intent(this, GlobalLogin::class.java))
                    finish()
                },
                onFinishClick = {
                    startActivity(Intent(this, GlobalLogin::class.java))
                    finish()
                }
            )
        }
    }
}
