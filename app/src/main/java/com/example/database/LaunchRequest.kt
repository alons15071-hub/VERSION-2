package com.example.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "launch_requests")
data class LaunchRequest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val puerto: String,
    val vesselName: String,
    val serviceType: String,
    val date: String,
    val time: String,
    val observations: String,
    val status: String, // "Completed", "In Progress", "Pending", "Cancelled"
    val timestamp: Long = System.currentTimeMillis()
)
