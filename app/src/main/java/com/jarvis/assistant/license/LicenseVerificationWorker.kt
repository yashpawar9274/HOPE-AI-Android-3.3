package com.jarvis.assistant.license

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

class LicenseVerificationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result =
        when (LicenseManager.verify(applicationContext)) {
            is VerifyOutcome.Licensed,
            VerifyOutcome.DemoExpired,
            is VerifyOutcome.NotLicensed,
            VerifyOutcome.SignInRequired -> Result.success()
            VerifyOutcome.NeedsInternet,
            is VerifyOutcome.Failure -> Result.retry()
        }

    companion object {
        private const val UNIQUE_WORK_NAME = "hope_license_periodic_verification"

        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<LicenseVerificationWorker>(
                LicenseConfig.REVERIFY_INTERVAL_MS,
                TimeUnit.MILLISECONDS
            ).build()
            WorkManager.getInstance(context.applicationContext).enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }
    }
}
