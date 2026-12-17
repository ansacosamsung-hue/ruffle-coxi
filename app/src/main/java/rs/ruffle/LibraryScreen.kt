package rs.ruffle

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class SwfItem(val title: String, val file: String)

private data class SwfSection(val name: String, val items: List<SwfItem>)

// Os ficheiros .swf ficam em app/src/main/assets/swf/
private val librarySections = listOf(
    SwfSection(
        "Paquímetros",
        listOf(
            SwfItem("Paquímetro · milímetro (0,05 mm)", "paquimetro-milimetro-05.swf"),
            SwfItem("Paquímetro · milímetro (0,02 mm)", "paquimetro-milimetro-02.swf"),
            SwfItem("Paquímetro digital · milímetro", "paquimetro-digital-milimetro.swf"),
            SwfItem("Paquímetro · polegada fracionada", "paquimetro-polegada-fracionada.swf"),
            SwfItem(
                "Paquímetro de relógio · polegada fracionada",
                "paquimetro-relogio-polegada-fracionada.swf"
            ),
            SwfItem("Paquímetro · componentes", "paquimetro-componentes.swf")
        )
    ),
    SwfSection(
        "Micrómetros",
        listOf(
            SwfItem("Micrómetro · milímetro (0,01 mm)", "micrometro-milimetro-centesimal.swf"),
            SwfItem(
                "Micrómetro · milímetro (0,01 mm) · formação do valor",
                "micrometro-milimetro-centesimo-formacao-valor.swf"
            ),
            SwfItem("Micrómetro · milímetro (0,001 mm)", "micrometro-milimetro-milesimal.swf"),
            SwfItem(
                "Micrómetro · milímetro (0,001 mm) · formação do valor",
                "micrometro-milimetro-milesimo-formacao-valor.swf"
            ),
            SwfItem("Micrómetro · polegada (0,001 pol)", "micrometro-polegada-milesimal.swf"),
            SwfItem(
                "Micrómetro · polegada (0,001 pol) · formação do valor",
                "micrometro-polegada-milesimal-formacao-valor.swf"
            ),
            SwfItem("Micrómetro · polegada (0,0001 pol)", "micrometro-polegada-decimo-milesimo.swf"),
            SwfItem(
                "Micrómetro · polegada (0,0001 pol) · formação do valor",
                "micrometro-polegada-decimo-milesimo-formacao-valor.swf"
            ),
            SwfItem(
                "Micrómetro interno · milímetro (0,01 mm)",
                "micrometro-interno-milimetro-centesimal-imicro.swf"
            ),
            SwfItem(
                "Micrómetro de profundidade · milímetro (0,01 mm)",
                "micrometro-profundidade-milimetro-centesimal.swf"
            )
        )
    ),
    SwfSection(
        "Autoavaliação",
        listOf(
            SwfItem(
                "Paquímetro nónio · milímetro (0,02 mm)",
                "autoavaliacao-paquimetro-nonio-vernier-milimetro-02.swf"
            ),
            SwfItem(
                "Paquímetro nónio · milímetro (0,05 mm)",
                "autoavaliacao-paquimetro-nonio-vernier-milimetro-05.swf"
            ),
            SwfItem(
                "Paquímetro nónio · polegada fracionária",
                "autoavaliacao-paquimetro-nonio-vernier-polegada-fracionaria.swf"
            ),
            SwfItem(
                "Paquímetro nónio · polegada (0,001 pol)",
                "autoavaliacao-paquimetro-nonio-vernier-polegada-milesimal.swf"
            ),
            SwfItem(
                "Paquímetro de relógio · polegada fracionária",
                "autoavaliacao-paquimetro-relogio-polegada-fracionaria.swf"
            ),
            SwfItem(
                "Micrómetro · milímetro (0,01 mm)",
                "autoavaliacao-micrometro-milimetro-centesimal_1.swf"
            ),
            SwfItem(
                "Micrómetro · milímetro (0,001 mm)",
                "autoavaliacao-micrometro-milimetro-milesimal.swf"
            ),
            SwfItem(
                "Micrómetro · polegada (0,001 pol)",
                "autoavaliacao-micrometro-polegada-milesimal.swf"
            ),
            SwfItem(
                "Micrómetro · polegada (0,0001 pol)",
                "autoavaliacao-micrometro-polegada-decimo-milesimo.swf"
            )
        )
    )
)

@Composable
fun LibraryScreen(openSwf: (uri: Uri) -> Unit, onBack: () -> Unit) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF040710), Color(0xFF091634)))
                )
                .padding(innerPadding)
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
                        color = Color(0xFF6EA5FF)
                    )
                }
            }
            Text(
                text = stringResource(id = R.string.library_title),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                librarySections.forEach { section ->
                    item {
                        Text(
                            text = section.name,
                            color = Color(0xFF6EA5FF),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 12.dp, bottom = 2.dp)
                        )
                    }
                    items(section.items) { swf ->
                        SwfCard(title = swf.title) {
                            openSwf(Uri.parse("asset:///swf/" + swf.file))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SwfCard(title: String, onClick: () -> Unit) {
    val shape = RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color(0xFF0F1B3A))
            .border(1.dp, Color(0xFF2A3F73), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Color(0xFF2F6BFF)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "▶", color = Color.White, fontSize = 14.sp)
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(text = title, color = Color(0xFFE6ECFA), fontSize = 16.sp)
    }
}
