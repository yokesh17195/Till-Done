package com.till.ldone.ui.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.till.ldone.R

@Composable
fun WelcomeScreen(onGetStarted:()->Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .safeDrawingPadding().verticalScroll(rememberScrollState())  ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_splash_logo),
            contentDescription = "App logo",
            modifier = Modifier.size(160.dp)
        )
        Spacer(modifier = Modifier.size(15.dp))
        Text(
            text = "Remember what you did last",
            fontSize = 22.sp,
            color = Color.White
        )
        Spacer(modifier = Modifier.size(10.dp))
        Text(
            text = "Add a repeating task once. Till Done tracks the date and reminds you until it's finished",
            fontSize = 16.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(modifier = Modifier.size(15.dp))
        Button(onClick = onGetStarted) {
            Text("Get Started")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen({

    })
}

