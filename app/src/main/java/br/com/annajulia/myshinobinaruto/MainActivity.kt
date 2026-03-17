package br.com.annajulia.myshinobinaruto

import android.graphics.Paint.Style
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.annajulia.mycaracternaruto.R
import br.com.annajulia.myshinobinaruto.ui.theme.MyShinobiNarutoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyShinobiNarutoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyShinobiScreen()
                }
            }
        }
    }
}

@Composable
fun MyShinobiScreen(
    modifier: Modifier = Modifier
) {
    //dar imports e colocar no inicio
    var shinobiSelected by remember{
        mutableStateOf(starters.first())
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.spacedBy(16.dp)
    ) {

        //aqui vai os componentes da tela
        Spacer(modifier = Modifier.size(10.dp))
        MyShinobiLogo()
        MyShinobiHeader(
            "Escolha seu shinobi"
        )
        MyShinobiCard(shinobiSelected)
        Spacer(modifier = Modifier.size(10.dp))
        MyShinobiOptionList(
            options = starters,
            shinobiSelected = shinobiSelected,
            onSelected = {shinobiSelected = it}
        )
    }
}

@Composable
fun MyShinobiLogo(modifier: Modifier = Modifier) {
    Image(
      painter = painterResource(R.drawable.naruto_logo),
        contentDescription = ""
    )
}

@Composable
fun MyShinobiHeader(label: String) {
    Text(
        text = label,
        color = Color.LightGray,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun MyShinobiCard(shinobi: Shinobi) {
    Column (horizontalAlignment =
    Alignment.CenterHorizontally){
        Image(
            painter = painterResource(id = shinobi.imageRes),
            contentDescription = shinobi.name,
            modifier = Modifier.size(400.dp)
        )
    }
}

@Composable
fun MyShinobiOption(
    selected: Boolean,
    shinobi: Shinobi,
    onSelected: (Shinobi) -> Unit
) {
    Column (
        modifier = Modifier
            .clickable { onSelected(shinobi) }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(
                id = when{
                    selected && shinobi.name == "Naruto" -> R.drawable.uzumaki
                    selected && shinobi.name == "Sasuke" -> R.drawable.uchiha
                    selected && shinobi.name == "Sakura" -> R.drawable.haruno
                    else -> R.drawable.konoha_white

                }
            ),
            contentDescription = shinobi.name,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
            text = shinobi.name,
            color = Color.LightGray,
            fontSize = 18.sp)

    }
}

@Composable
fun MyShinobiOptionList(
    options: List<Shinobi>,
    shinobiSelected: Shinobi,
    onSelected: (Shinobi) -> Unit,
) {
    Row (horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEach{
            shinobi -> MyShinobiOption(
              shinobi = shinobi,
                selected = shinobi == shinobiSelected,
                onSelected = onSelected
            )
        }
    }
}

//classe objeto shinobi
data class Shinobi(
    val name : String = "",
    val imageRes: Int = R.drawable.uzumaki
)

val starters = listOf(
    Shinobi("Naruto", R.drawable.naruto),
    Shinobi("Sasuke", R.drawable.sasuke),
    Shinobi("Sakura", R.drawable.sakura)
)

@Preview
@Composable
private fun MyShinobiScreenPreview() {
    MyShinobiScreen()
}