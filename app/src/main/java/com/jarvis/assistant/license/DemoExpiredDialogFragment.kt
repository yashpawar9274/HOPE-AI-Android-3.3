package com.jarvis.assistant.license

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class DemoExpiredDialogFragment : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): AlertDialog {
        isCancelable = false
        val title = requireArguments().getString(ARG_TITLE).orEmpty()
        val message = requireArguments().getString(ARG_MESSAGE).orEmpty()
        val upgradeUrl = requireArguments().getString(ARG_UPGRADE_URL)
            ?.takeIf { Uri.parse(it).let { uri -> uri.scheme == "https" && uri.host == "hope-ai.sites.tab.bot" } }
            ?: LicenseConfig.DEMO_UPGRADE_URL

        return MaterialAlertDialogBuilder(requireContext())
            .setTitle(title)
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton("Upgrade Full Plan") { _, _ ->
                LicenseManager.consumeDemoExpiredNotice(requireContext())
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(upgradeUrl)))
                } catch (error: ActivityNotFoundException) {
                    Toast.makeText(
                        requireContext(),
                        "No browser found. Open $upgradeUrl",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            .setNegativeButton("OK") { _, _ ->
                LicenseManager.consumeDemoExpiredNotice(requireContext())
            }
            .create()
    }

    companion object {
        const val TAG = "demo_expired_notice"
        private const val ARG_TITLE = "title"
        private const val ARG_MESSAGE = "message"
        private const val ARG_UPGRADE_URL = "upgrade_url"

        fun newInstance(notice: DemoExpiredNotice) = DemoExpiredDialogFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_TITLE, notice.title)
                putString(ARG_MESSAGE, notice.message)
                putString(ARG_UPGRADE_URL, notice.upgradeUrl)
            }
        }
    }
}
