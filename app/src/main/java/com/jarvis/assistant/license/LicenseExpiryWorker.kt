package com.jarvis.assistant.license

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

class LicenseExpiryWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        if (LicenseManager.currentUser(applicationContext) == null) return Result.success()
        return when (LicenseManager.verify(applicationContext)) {
            is VerifyOutcome.Licensed,
            VerifyOutcome.DemoExpired,
            is VerifyOutcome.NotLicensed,
            is VerifyOutcome.SignInRequired -> Result.success()
            VerifyOutcome.NeedsInternet,
            is VerifyOutcome.Failure -> Result.retry()
        }
    }

    companion object {
        private const val UNIQUE_WORK_NAME = "hope_demo_license_expiry_check"

        fun schedule(context: Context, plan: String, validUntilMillis: Long?) {
            val workManager = WorkManager.getInstance(context.applicationContext)
            if (!plan.equals("demo", ignoreCase = true) || validUntilMillis == null) {
                workManager.cancelUniqueWork(UNIQUE_WORK_NAME)
                return
            }
            val delayMillis = (validUntilMillis - System.currentTimeMillis()).coerceAtLeast(0L)
            val request = OneTimeWorkRequestBuilder<LicenseExpiryWorker>()
                .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
                .build()
            workManager.enqueueUniqueWork(UNIQUE_WORK_NAME, ExistingWorkPolicy.REPLACE, request)
        }

        fun cancel(context: Context) {
            WorkManager.getInstance(context.applicationContext).cancelUniqueWork(UNIQUE_WORK_NAME)
        }
    }
}
