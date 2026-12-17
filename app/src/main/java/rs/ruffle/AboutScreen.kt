
package rs.ruffle

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AboutScreen(onBack: () -> Unit) {
    val context = LocalContext.current

    val versionName = try {
        context.packageManager
            .getPackageInfo(context.packageName, 0)
            .versionName ?: ""
    } catch (e: Exception) {
        ""
    }

    Scaffold(
        containerColor = Color(0xFF040710)
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF020713),
                            Color(0xFF091634),
                            Color(0xFF020713)
                        )
                    )
                )
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // VOLTAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text(
                        "←  Voltar",
                        color = Color(0xFF65A5FF),
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // FOTOGRAFIA ORIGINAL
            Image(
                painter = painterResource(R.drawable.minha_foto),
                contentDescription = "Antunes Samuel Coxi",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(170.dp)
                    .clip(CircleShape)
                    .border(
                        3.dp,
                        Color(0xFF258BFF),
                        CircleShape
                    )
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Antunes Samuel Coxi",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Text(
                text = "ansaco · tumuxi",
                color = Color(0xFF65A5FF),
                fontSize = 19.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ÍCONE VERDADEIRO DA APLICAÇÃO
            Image(
                painter = painterResource(
                    R.drawable.ic_launcher_foreground
                ),
                contentDescription = "Ícone da aplicação COXI MAKER",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(115.dp)
            )

            // NOME DA MARCA
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(color = Color.White)
                    ) {
                        append("COXI ")
                    }

                    withStyle(
                        SpanStyle(color = Color(0xFF168BFF))
                    ) {
                        append("MAKER")
                    }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(18.dp))

            // DESCRIÇÃO
            Text(
                text = "Versão personalizada do Ruffle, o emulador " +
                    "de Flash de código aberto, com uma biblioteca " +
                    "de simuladores de metrologia.",
                color = Color(0xFFB5C6E5),
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 26.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // SERVIÇOS COXI MAKER
            AdCard()

            Spacer(modifier = Modifier.height(25.dp))

            // CONTACTO WHATSAPP
            Button(
                onClick = {
                    try {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://wa.me/244955017717")
                        )
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        // Evita encerrar a aplicação
                    }
                },
                modifier = Modifier
                    .width(300.dp)
                    .height(64.dp),
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF20E66A),
                    contentColor = Color.Black
                )
            ) {
                Text(
                    text = "WhatsApp · 955 017 717",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // VERSÃO
            Text(
                text = "Versão $versionName",
                color = Color(0xFF8DA9D6),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}

@Composable
private fun AdCard() {
    val shape = RoundedCornerShape(25.dp)

    Column(
        modifier = Modifier
            .padding(horizontal = 22.dp)
            .fillMaxWidth()
            .clip(shape)
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF102D69),
                        Color(0xFF0A1735)
                    )
                )
            )
            .border(
                2.dp,
                Color(0xFF168BFF),
                shape
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "COXI MAKER · SERVIÇOS",
            color = Color(0xFF20BFFF),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Fazemos criação de aplicativos e sites",
            color = Color.White,
            fontSize = 23.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Tem uma ideia? Fale connosco no WhatsApp.",
            color = Color(0xFFB5CFF5),
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            ServiceLabel("Aplicativos")
            ServiceLabel("Sites")
        }
    }
}

@Composable
private fun ServiceLabel(label: String) {
    Text(
        text = label,
        color = Color.White,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(Color(0xFF176BFF))
            .padding(
                horizontal = 17.dp,
                vertical = 9.dp
            )
    )
}
