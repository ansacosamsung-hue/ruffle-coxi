package rs.ruffle

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: ""
    } catch (_: Exception) {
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
                        listOf(Color(0xFF020713), Color(0xFF091634), Color(0xFF020713))
                    )
                )
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text(
                        text = "←  " + stringResource(id = R.string.library_back),
                        color = Color(0xFF65A5FF),
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Image(
                painter = painterResource(id = R.drawable.minha_foto),
                contentDescription = "Antunes Samuel Coxi",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(170.dp)
                    .clip(CircleShape)
                    .border(3.dp, Color(0xFF258BFF), CircleShape)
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

            // Usa diretamente o PNG do ícone real, sem passar pelo XML intermediário.
            Image(
                painter = painterResource(id = R.drawable.coxi_swf_launcher_foreground),
                contentDescription = "Ícone da aplicação COXI MAKER",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(112.dp)
            )

            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White)) { append("COXI ") }
                    withStyle(SpanStyle(color = Color(0xFF168BFF))) { append("MAKER") }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = stringResource(id = R.string.about_description),
                color = Color(0xFFB5C6E5),
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 26.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            ServicesCard()

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                onClick = {
                    val whatsappIntent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://wa.me/244955017717")
                    )
                    try {
                        context.startActivity(whatsappIntent)
                    } catch (_: Exception) {
                        // Mantém o ecrã aberto se não houver aplicação para abrir o link.
                    }
                },
                modifier = Modifier.width(300.dp).height(62.dp),
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF20E66A),
                    contentColor = Color(0xFF04210F)
                )
            ) {
                Text(
                    text = "WhatsApp · 955 017 717",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = stringResource(id = R.string.about_version, versionName),
                color = Color(0xFF8DA9D6),
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}

@Composable
private fun ServicesCard() {
    val shape = RoundedCornerShape(25.dp)
    Column(
        modifier = Modifier
            .padding(horizontal = 22.dp)
            .fillMaxWidth()
            .clip(shape)
            .background(
                Brush.linearGradient(listOf(Color(0xFF102D69), Color(0xFF0A1735)))
            )
            .border(2.dp, Color(0xFF168BFF), shape)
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
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
            .padding(horizontal = 17.dp, vertical = 9.dp)
    )
}
