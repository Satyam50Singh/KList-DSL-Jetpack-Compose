package com.satya.klist_dsl_jetpackcompose.klist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object KList {
    operator fun invoke(): Builder = Builder()

    fun padding(dp: Dp) = Builder().padding(dp)

    fun header(title: String) = Builder().header(title)

    fun <T> items(list: List<T>, itemContent: @Composable (T) -> Unit) =
        Builder().items(list, itemContent)

    class Builder internal constructor(
        private val padding: Dp = 0.dp,
        private val entries: List<Entry> = emptyList(),
        private val enableDividers: Boolean = false,
        private val onAnyItemClick: ((Any) -> Unit)? = null,
    ) {
        sealed class Entry {
            data class Header(val title: String) : Entry()
            data class Items<T>(
                val list: List<T>,
                val content: @Composable (T) -> Unit,
            ) : Entry()
        }

        fun padding(dp: Dp) = copy(padding = dp)

        fun header(title: String) = copy(entries = entries + Entry.Header(title))

        fun <T> items(list: List<T>, itemContent: @Composable (T) -> Unit) =
            copy(entries = entries + Entry.Items(list, itemContent))

        fun dividers(enabled: Boolean = true) = copy(enableDividers = enabled)

        fun clickable(onClick: (Any) -> Unit) = copy(onAnyItemClick = onClick)

        @Composable
        fun render(modifier: Modifier = Modifier) {
            LazyColumn(modifier = modifier.padding(padding)) {
                entries.forEach { entry ->
                    when (entry) {
                        is Entry.Header -> {
                            item(key = "header-${entry.title}") {
                                Text(
                                    text = entry.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                                if (enableDividers) Divider()
                            }
                        }

                        is Entry.Items<*> -> {
                            @Suppress("UNCHECKED_CAST")
                            val list = entry.list as List<Any>
                            items(
                                items = list,
                                key = { it.hashCode() }
                            ) { item ->
                                val clickModifier = if (onAnyItemClick != null) {
                                    Modifier.clickable { onAnyItemClick.invoke(item) }
                                } else Modifier

                                (entry as Entry.Items<Any>).content(item)

                                if (enableDividers) Divider()
                            }
                        }
                    }
                }
            }
        }

        private fun copy(
            padding: Dp = this.padding,
            entries: List<Entry> = this.entries,
            enableDividers: Boolean = this.enableDividers,
            onAnyItemClick: ((Any) -> Unit)? = this.onAnyItemClick,
        ) = Builder(padding, entries, enableDividers, onAnyItemClick)
    }
}