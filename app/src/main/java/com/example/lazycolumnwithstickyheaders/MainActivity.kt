@file:OptIn(ExperimentalFoundationApi::class)
package com.example.lazycolumnwithstickyheaders

import java.util.Locale

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lazycolumnwithstickyheaders.ui.theme.LazyColumnWithStickyHeadersTheme
import kotlinx.coroutines.launch
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.material3.ListItem


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyColumnWithStickyHeadersTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ContactsScreen()
                }
            }
        }
    }
}

data class Contact(val name: String, val phone: String)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ContactsScreen() {
    val contacts = remember { generateSampleContacts(100) }          // ≥ 50
    val grouped = remember(contacts) {
        contacts.sortedBy { it.name }
            .groupBy { it.name.first().uppercaseChar() }
            .toSortedMap()
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val showFab by remember { derivedStateOf { listState.firstVisibleItemIndex > 10 } }

    Scaffold(
        floatingActionButton = {
            if (showFab) {
                FloatingActionButton(
                    onClick = { scope.launch { listState.animateScrollToItem(0) } }
                ) {
                    Text("Top")
                }
            }
        }
    ) { inner ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
        ) {
            grouped.forEach { (letter, people) ->
                stickyHeader {
                    Header(letter)
                }
                items(people, key = { it.name }) { c ->
                    ContactRow(c)
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun Header(letter: Char) {
    Text(
        text = letter.toString(),
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun ContactRow(contact: Contact) {
    ListItem(
        headlineContent = { Text(contact.name) },
        supportingContent = { Text(contact.phone) }
    )
    HorizontalDivider()
}


private fun generateSampleContacts(n: Int): List<Contact> {
    val firsts = listOf(
        "Alice","Amy","Ava","Ben","Bella","Brian","Cathy","Chris","Cindy","David",
        "Diana","Ethan","Eva","Frank","Fiona","Grace","Gavin","Hannah","Henry","Ivy",
        "Jack","Jade","Kate","Leo","Lily","Mason","Mia","Nina","Noah","Olivia",
        "Oscar","Penny","Paul","Quinn","Queen","Rose","Ryan","Sophie","Sam","Tina",
        "Tom","Uma","Uri","Vera","Victor","Wendy","Will","Xena","Yara","Zoe"
    )
    val lasts = listOf(
        "Anderson","Brown","Clark","Davis","Evans","Foster","Garcia","Hall","Irwin","Johnson",
        "King","Lopez","Miller","Nelson","Owens","Parker","Quincy","Roberts","Smith","Taylor",
        "Upton","Valdez","White","Xu","Young","Zimmer"
    )
    return List(n) { i ->
        val name = "${firsts[i % firsts.size]} ${lasts[(i * 7) % lasts.size]}"
        val phone = String.format(Locale.US, "(617) %03d-%04d", (100 + i) % 1000, (1234 + i) % 10000)
        Contact(name, phone)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LazyColumnWithStickyHeadersTheme {
        ContactsScreen()
    }
}