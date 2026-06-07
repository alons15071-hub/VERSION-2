package com.example.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LaunchRequestDao {
    @Query("SELECT * FROM launch_requests ORDER BY timestamp DESC")
    fun getAllRequests(): Flow<List<LaunchRequest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequest(request: LaunchRequest)

    @Delete
    suspend fun deleteRequest(request: LaunchRequest)

    @Query("DELETE FROM launch_requests")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM launch_requests")
    suspend fun getCount(): Int
}
