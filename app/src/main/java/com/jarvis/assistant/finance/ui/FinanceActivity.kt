package com.jarvis.assistant.finance.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.fragment.app.FragmentActivity

/** Kisi bhi button se: FinanceActivity.start(context). XML ya Compose, dono app mein chalega. */
class FinanceActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface { HopeFinanceScreen() } } }
    }

    companion object {
        fun start(ctx: Context) = ctx.startActivity(Intent(ctx, FinanceActivity::class.java))
    }
}
