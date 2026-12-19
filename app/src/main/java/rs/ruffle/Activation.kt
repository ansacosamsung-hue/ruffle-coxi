package rs.ruffle

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.util.Base64
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File
import java.security.KeyFactory
import java.security.MessageDigest
import java.security.Signature
import java.security.spec.X509EncodedKeySpec

/**
 * Ativação por código preso ao telemóvel.
 * O telemóvel mostra um ID; o dono gera um código para esse ID com a página
 * "gerador_codigos.html" (assinatura ECDSA). A app só leva a chave PÚBLICA.
 */
object Activation {
    private const val PUBLIC_KEY = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEF2NHD+FBNWQXyWTj07KlAeDf881D1j+fYBNlpz049X90oQufXoPBudMHZe3y05Loie0xrLdzu00T+uLRXxV1UQ=="
    private const val ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
    private const val FILE_NAME = "activation.dat"

    private fun rawId(context: Context): String {
        val androidId = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ANDROID_ID
        ) ?: "unknown"
        val hash = MessageDigest.getInstance("SHA-256")
            .digest((androidId + ":" + context.packageName).toByteArray(Charsets.UTF_8))
        val sb = StringBuilder()
        var bits = 0
        var acc = 0
        for (i in 0 until 5) {
            acc = (acc shl 8) or (hash[i].toInt() and 0xFF)
            bits += 8
            while (bits >= 5) {
                bits -= 5
                sb.append(ALPHABET[(acc shr bits) and 31])
            }
            acc = acc and ((1 shl bits) - 1)
        }
        return sb.toString()
    }

    /** ID mostrado ao utilizador, no formato XXXX-XXXX. */
    fun deviceId(context: Context): String {
        val id = rawId(context)
        return id.substring(0, 4) + "-" + id.substring(4)
    }

    private fun verify(id: String, code: String): Boolean {
        return try {
            val signature = Base64.decode(code, Base64.URL_SAFE)
            val key = KeyFactory.getInstance("EC")
                .generatePublic(X509EncodedKeySpec(Base64.decode(PUBLIC_KEY, Base64.DEFAULT)))
            val verifier = Signature.getInstance("SHA256withECDSA")
            verifier.initVerify(key)
            verifier.update(("coximarker:" + id).toByteArray(Charsets.UTF_8))
            verifier.verify(signature)
        } catch (e: Exception) {
            false
        }
    }

    // noBackupFilesDir fica fora da cópia de segurança do Android:
    // ao desinstalar e reinstalar, a ativação desaparece e o código volta a ser pedido.
    private fun file(context: Context) = File(context.noBackupFilesDir, FILE_NAME)

    fun isActivated(context: Context): Boolean {
        return try {
            val f = file(context)
            f.exists() && verify(rawId(context), f.readText().trim())
        } catch (e: Exception) {
            false
        }
    }

    fun tryActivate(context: Context, input: String): Boolean {
        val code = input.filter { !it.isWhitespace() }
        if (code.isEmpty() || !verify(rawId(context), code)) {
            return false
        }
        return try {
            file(context).writeText(code)
            true
        } catch (e: Exception) {
            false
        }
    }
}

@Composable
fun ActivationScreen(onActivated: () -> Unit) {
    val context = LocalContext.current
    val id = remember { Activation.deviceId(context) }
    var code by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF040710), Color(0xFF091634)))
                )
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier.size(110.dp)
            )
            Text(
                text = "Ativação",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Esta app precisa de um código para ser usada.",
                color = Color(0xFF9DB0D6),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF0F1B3A))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "O ID do teu telemóvel",
                    color = Color(0xFF9DB0D6),
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = id,
                    color = Color(0xFF6EA5FF),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FilledTonalButton(onClick = {
                        copyToClipboard(context, "ID", id)
                        Toast.makeText(context, "ID copiado", Toast.LENGTH_SHORT).show()
                    }) {
                        Text("Copiar ID")
                    }
                    Button(onClick = {
                        val text = "Olá! Quero ativar a app. O meu ID é: " + id
                        try {
                            context.startActivity(
                                Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("https://wa.me/244955017717?text=" + Uri.encode(text))
                                )
                            )
                        } catch (e: Exception) {
                            // Sem aplicação para abrir a ligação
                        }
                    }) {
                        Text("Pedir código")
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            OutlinedTextField(
                value = code,
                onValueChange = {
                    code = it
                    error = false
                },
                label = { Text("Código de ativação") },
                isError = error,
                minLines = 2,
                maxLines = 4,
                modifier = Modifier.fillMaxWidth()
            )
            if (error) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Código inválido para este telemóvel.",
                    color = Color(0xFFFF8A80)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = {
                    code = pasteFromClipboard(context)
                    error = false
                }) {
                    Text("Colar", color = Color(0xFF6EA5FF))
                }
                Button(onClick = {
                    if (Activation.tryActivate(context, code)) {
                        onActivated()
                    } else {
                        error = true
                    }
                }) {
                    Text("Ativar")
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

private fun copyToClipboard(context: Context, label: String, text: String) {
    val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    manager.setPrimaryClip(ClipData.newPlainText(label, text))
}

private fun pasteFromClipboard(context: Context): String {
    val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    return manager.primaryClip?.getItemAt(0)?.coerceToText(context)?.toString() ?: ""
}
