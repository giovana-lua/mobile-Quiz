package com.aulasandroid.quiz.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aulasandroid.quiz.R

@Composable
fun QuestionsScreen(modifier: Modifier) {
    val rosaFundo = Color(254, 147, 211, 255)
    val verdeCard = Color(111, 215, 163, 255)

    Column(modifier = Modifier
        .fillMaxSize()
        .background(rosaFundo),
        verticalArrangement = Arrangement.spacedBy(38.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally


    ) {
        Image( modifier = Modifier
            .size(90.dp),
            //.offset(y = (-220).dp),

            painter = painterResource(R.drawable.quiz),
            contentDescription = "logo app"
        )
        //Spacer(modifier = Modifier .height(40.dp))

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
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,

            ) {
                Text(modifier = Modifier.fillMaxWidth(),
                    text = "Pergunta 1 de 3",
                    textAlign = TextAlign.Center
                    )
            }


        }// fecha primeiro card

        //Spacer(modifier = Modifier .height(20.dp))

        Card( modifier = Modifier
            .size(380.dp),


            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(4.dp)


        ) {

            Column(modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(15.dp, alignment = Alignment.CenterVertically)
            ) {

                Text(text = "Qual a capital da frança?",
                    fontSize = 24.sp
                )

// Botões
            Column(modifier = Modifier
                .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(15.dp, alignment = Alignment.CenterVertically)
            ) {
                OutlinedButton( modifier = Modifier .fillMaxWidth(),
                    onClick = {

                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.LightGray)

                ) {
                    Text(modifier = Modifier.fillMaxWidth(),
                        text = "Londres",
                        textAlign = TextAlign.Start,
                        color = Color.Black
                    )
                }
                /**************************************************************/
                OutlinedButton( modifier = Modifier .fillMaxWidth(),
                    onClick = {

                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Text(modifier = Modifier.fillMaxWidth(),
                        text = "Berlim",
                        textAlign = TextAlign.Left,
                        color = Color.Black
                        )
                }

                /**********************************************************/
                OutlinedButton(modifier = Modifier .fillMaxWidth(),
                    onClick = {

                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Text(modifier = Modifier.fillMaxWidth(),
                        text = "Paris",
                        color = Color.Black,
                        textAlign = TextAlign.Start
                        )
                }

                /**********************************************************/
                OutlinedButton(modifier = Modifier .fillMaxWidth(),
                    onClick = {

                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Text(modifier = Modifier .fillMaxWidth(),
                        text = "Madri",
                        textAlign = TextAlign.Start,
                        color = Color.Black
                        )
                }

                }

            }//fecha coluna pergunta




        }


    }// fecha a coluna



}