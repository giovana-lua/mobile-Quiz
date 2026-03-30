package com.aulasandroid.quiz.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aulasandroid.quiz.R


@Composable
fun EndScreen(navController: NavController) {

    val azulFundo = Color(98, 219, 251, 255)

    val amarelo = Color(254, 223, 48, 255)

    val verdeCard = Color(111, 215, 163, 255)



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.spacedBy(30.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            modifier = Modifier
                .size(60.dp),
            //.offset(y = (-120).dp),

            painter = painterResource(R.drawable.quiz),
            contentDescription = "logo app"
        )


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(azulFundo),
            verticalArrangement = Arrangement.spacedBy(20.dp, alignment = Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedCard(
                modifier = Modifier
                    //.offset(y = (-180).dp)
                    .width(240.dp)
                    .height(45.dp),


                colors = CardDefaults.cardColors(
                    containerColor = verdeCard
                ),
                border = BorderStroke(1.dp, Color.Black)


            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    //verticalAlignment = Alignment.CenterVertically

                    ) {
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Bom trabalho!",
                        fontWeight = FontWeight.W400,
                        fontSize = 24.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }



            Text(
                modifier = Modifier,
                //.offset(y = (-40).dp),
                text = "Você acertou 1 de 3 perguntas",
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp,
                color = Color.Black
            )
        }// fecha a coluna do card

            OutlinedButton(
                modifier = Modifier
                    .width(200.dp),

                onClick = {navController.navigate("start")},

                colors = ButtonDefaults.buttonColors(
                    containerColor = amarelo,
                    contentColor = Color.Black
                )
            )

            {
                Text(text = "JOGAR NOVAMENTE!")
            }


        }

    }

