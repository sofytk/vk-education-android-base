package ru.sochasapps.vk_education_android_base

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ru.sochasapps.vk_education_android_base.ui.theme.VkeducationandroidbaseTheme
import androidx.core.net.toUri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VkeducationandroidbaseTheme {
                MainScreen()
            }
        }
    }
}


@Composable
fun MainScreen() {
    var inputText by remember { mutableStateOf(" ") }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp), contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(25.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Введите текст") },
            )

            OutlinedButton(
                onClick = {
                    val intent = Intent(context, SecondActivity::class.java).apply {
                            putExtra(
                                "input_text",
                                inputText
                            )
                        }
                    context.startActivity(intent)
                }) {
                Text(text = "Открыть вторую Activity")
            }

            OutlinedButton(
                onClick = {
                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, inputText)
                    }
                    val shareIntent = Intent.createChooser(sendIntent, "Поделиться через...")
                    context.startActivity(shareIntent)
                }) {
                Text(text = "Поделиться текстом")
            }

            Button(
                onClick = {
                    val phoneNumber = inputText.takeIf { it.isNotBlank() } ?: "1234567890"
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = "tel:$phoneNumber".toUri()
                    }
                    context.startActivity(intent)
                }) {
                Text(text = "Позвонить другу")
            }


        }
    }
}







