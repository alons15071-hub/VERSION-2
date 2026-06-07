package com.example.repository

import com.example.database.LaunchRequest
import com.example.database.LaunchRequestDao
import kotlinx.coroutines.flow.Flow

class LaunchRepository(private val launchRequestDao: LaunchRequestDao) {
    val allRequests: Flow<List<LaunchRequest>> = launchRequestDao.getAllRequests()

    suspend fun insert(request: LaunchRequest) {
        launchRequestDao.insertRequest(request)
    }

    suspend fun delete(request: LaunchRequest) {
        launchRequestDao.deleteRequest(request)
    }

    suspend fun clear() {
        launchRequestDao.clearAll()
    }
}
