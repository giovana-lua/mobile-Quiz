package com.aulasandroid.quiz

import android.R.attr.contentDescription
import android.R.attr.onClick
import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.aulasandroid.quiz.ui.theme.QuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   StartScreen(modifier = Modifier.padding(innerPadding))




                }
            }
        }
    }
}

@Composable
fun StartScreen(modifier: Modifier = Modifier) {

    var azulFundo = Color(98, 219, 251, 255)

    var amarelo = Color(254, 223, 48, 255)

    Column(modifier = Modifier
        .fillMaxSize()
        .background(azulFundo),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

            Image( modifier = Modifier
                .offset(y = (-120).dp),

                painter = painterResource(R.drawable.quiz),
                contentDescription = "logo app"
            )


            Text( modifier = Modifier
                .offset(y = (-30).dp),
                text = "QUIZATRON 3000",
                fontWeight = FontWeight.W400,
                fontSize = 32.sp,
                color = Color.Black
            )

            Button( modifier = Modifier
                .width(200.dp),

                onClick = {},

                colors = ButtonDefaults.buttonColors(
                    containerColor = amarelo,
                    contentColor = Color.Black
                )
            )

            {
                Text(text = "COMEÇAR!")
            }



    }
}