package com.example.maioridade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TelaIdade()
        }
    }
}

@androidx.compose.runtime.Composable
fun TelaIdade() {

    var idade by remember {
        mutableStateOf(17)
    }

    val azul = Color(0xFF4A61B8)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF7FC)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Qual é a sua idade?",
            color = azul,
            fontSize = 40.sp,
            fontWeight = FontWeight.Normal
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Aperte os botões para informar a sua idade",
            color = Color(0xFF303039),
            fontSize = 20.sp
        )

        Spacer(
            modifier = Modifier.height(60.dp)
        )

        Text(
            text = idade.toString(),
            color = Color(0xFF292931),
            fontSize = 52.sp,
            fontWeight = FontWeight.Normal
        )

        Spacer(
            modifier = Modifier.height(55.dp)
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Botão diminuir
            Button(
                onClick = {
                    if (idade > 0) {
                        idade--
                    }
                },
                enabled = idade > 0,
                modifier = Modifier
                    .width(100.dp)
                    .height(100.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = azul
                )
            ) {
                Text(
                    text = "-",
                    color = Color.White,
                    fontSize = 42.sp
                )
            }

            Spacer(
                modifier = Modifier.width(45.dp)
            )

            // Botão aumentar
            Button(
                onClick = {
                    if (idade < 180) {
                        idade++
                    }
                },
                enabled = idade < 180,
                modifier = Modifier
                    .width(100.dp)
                    .height(100.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = azul
                )
            ) {
                Text(
                    text = "+",
                    color = Color.White,
                    fontSize = 48.sp
                )
            }
        }

        Spacer(
            modifier = Modifier.height(55.dp)
        )

        // Verificação da maioridade
        if (idade < 18) {

            Text(
                text = "Você é MENOR de idade",
                color = azul,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

        } else {

            Text(
                text = "Você é MAIOR de idade",
                color = azul,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}