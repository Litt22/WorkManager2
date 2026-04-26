package com.example.workmanager.util

import android.content.Context
import android.os.Message
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.workmanager.RememberWorker

fun scheduleReminde(context: Context, message: String, delayInTime: Long) {
    val inputData = Data.Builder().putString("reminderMessage", message).build()

    val workRequest = OneTimeWorkRequestBuilder<RememberWorker>()
        .setInputData(inputData)
        .setInitialDelay(delayInTime, java.util.concurrent.TimeUnit.MINUTES)
        .build()

    WorkManager.getInstance(context).enqueue(workRequest)
}