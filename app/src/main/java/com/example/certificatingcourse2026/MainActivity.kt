package com.example.certificatingcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificatingcourse2026.ui.theme.CertificatingCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CertificatingCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Horacio Parra García",
                        number = 2,
                        course = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(name: String, number: Int, course: String, modifier: Modifier = Modifier) {
    Column(

        modifier = modifier

        .fillMaxSize()
            .padding(50.dp),
        verticalArrangement = Arrangement.Center

    ) {
         Row(modifier = Modifier.fillMaxWidth(),
             horizontalArrangement = Arrangement.SpaceAround,
             verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter =
                painterResource(id = R.drawable.escudofi),
            contentDescription = null,
            modifier = Modifier.size(50.dp, 50.dp),
            alpha = 0.60F

        )

             Text(
                 text = "Departamento de Mecatrónica",
                 fontSize = 10.sp,
                 fontWeight = FontWeight.Bold,
             )

        Image(
            painter =
                painterResource(id = R.drawable.escudounam),
            contentDescription = null,
            modifier = Modifier.size(50.dp, 50.dp),
            alpha = 0.60F

        )
        }


        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Este certificado se entrega a:",
            fontSize = 15.sp,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )



        Box(
            contentAlignment = Alignment.Center,
        ){
// Esta es una función para agregar imagenes previamente cargadas
        Image(
            painter =
                painterResource(id = R.drawable.android),
            contentDescription = null,
            alpha = 0.25F

        )
        Text(
            text = name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        }
        Text(text = "Ha completado de manera exitosa $number horas del curso de",
            fontSize = 10.sp,
                    modifier = modifier
                    .fillMaxWidth(),
            textAlign = TextAlign.Center
            )

        Text(text = " $course",
            fontSize = 20.sp,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(80.dp))

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically){
        Image(
            painter =
                painterResource(id = R.drawable.firmauno),
            contentDescription = null,
            modifier = Modifier.size(50.dp, 50.dp),
            alpha = 1F
        )
        Image(
            painter =
                painterResource(id = R.drawable.firmados),
            contentDescription = null,
            modifier = Modifier.size(50.dp, 50.dp),
            alpha = 1F
        )
        }

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically){
        Text(text = "Ricardo Macías",
        fontSize = 10.sp, fontWeight = FontWeight.Bold,
            )
        Text(text = "Juan Cantú",
            fontSize = 10.sp, fontWeight = FontWeight.Bold,
        )
        }
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically){
            Text(text = "Representante",
                fontSize = 10.sp,
            )
            Text(text = "Representante",
                fontSize = 10.sp,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CertificatingCourse2026Theme {
        CertificatingCourse("Horacio Parra García", 2, course = "Android")
    }
}
