package com.example.feedbackapp

import android.content.Intent
import android.os.Bundle
import androidx.compose.ui.tooling.preview.Preview
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.example.feedbackapp.R
import com.example.feedbackapp.ui.theme.FeedbackAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FeedbackAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   PersonalDetailsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PersonalDetailsScreen(modifier: Modifier = Modifier){
    val context = LocalContext.current

    val errNameRequired = stringResource(R.string.error_name_required)
    val errEmailRequired = stringResource(R.string.error_email_invalid)
    val errPhoneRequired = stringResource(R.string.error_phone_invalid)

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = stringResource(R.string.step1_title),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it; nameError = null },
            label = { Text(stringResource(R.string.hint_full_name)) },
            isError = nameError != null,
            supportingText = { nameError?.let { Text(it) } },
            singleLine = true, 
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; emailError = null },
            label = { Text(stringResource(R.string.hint_email)) },
            isError = emailError != null,
            supportingText = { emailError?.let { Text(it) } },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it; phoneError = null },
            label = { Text(stringResource(R.string.hint_phone)) },
            isError = phoneError != null,
            supportingText = { phoneError?.let { Text(it) } },
            keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val n = name.trim()
                val e = email.trim()
                val p = phone.trim()

                nameError = if(n.isEmpty()) errNameRequired else null
                emailError = if(!Patterns.EMAIL_ADDRESS.matcher(e).matches()) errEmailRequired else null
                phoneError = if(p.length < 7) errPhoneRequired else null

                if(nameError == null && emailError == null && phoneError == null){
                    val intent = Intent(context, ExperienceActivity::class.java).apply{
                        putExtra("name", n)
                        putExtra("email", e)
                        putExtra("phone", p)
                    }
                    context.startActivity(intent)
                }

            }, 
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text(stringResource(R.string.btn_next))
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FeedbackAppTheme {
        Greeting("Android")
    }
}