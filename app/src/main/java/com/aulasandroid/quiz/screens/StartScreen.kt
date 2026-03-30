package com.aulasandroid.quiz.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aulasandroid.quiz.R


@Composable
fun StartScreen(navController: NavController) {

    val azulFundo = Color(98, 219, 251, 255)

    val amarelo = Color(254, 223, 48, 255)



    Column(modifier = Modifier
        .fillMaxSize()
        .background(azulFundo),
        verticalArrangement = Arrangement.spacedBy(100.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image( modifier = Modifier
            .size(120.dp),
            //.offset(y = (-120).dp),

            painter = painterResource(R.drawable.quiz),
            contentDescription = "logo app"
        )


        Text( modifier = Modifier,
            //.offset(y = (-40).dp),
            text = "QUIZATRON 3000",
            fontWeight = FontWeight.W400,
            fontSize = 32.sp,
            color = Color.Black
        )

        OutlinedButton( modifier = Modifier
            .width(200.dp),

            onClick ={navController.navigate("questions")},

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