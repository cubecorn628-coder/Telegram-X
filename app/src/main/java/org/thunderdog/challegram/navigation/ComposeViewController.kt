package org.thunderdog.challegram.navigation

import android.content.Context
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import org.thunderdog.challegram.telegram.Tdlib

abstract class ComposeViewController<T : Any>(context: Context, tdlib: Tdlib) : ViewController<T>(context, tdlib) {

    override fun onCreateView(context: Context): View {
        return ComposeView(context).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                Content()
            }
        }
    }

    @Composable
    abstract fun Content()
}
