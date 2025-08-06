package com.example.smarttvproject

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.tv.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import com.example.smarttvproject.ui.theme.SmartTVProjectTheme
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartTVProjectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape
                ) {
                    navegacion()
                }
            }
        }
    }
}

@Composable
fun navegacion(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "inicio"){
        composable("inicio") { pantallaPrincipal(navController) }
    }

}

@Composable
fun pantallaPrincipal(navController: NavHostController){
    val focusRequester = remember { FocusRequester() }

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.3f))
        ){
            item {
                Text(
                    text = "Lista de Aplicaciones",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .focusable()
                        .padding(16.dp)
                ) {
                    item{
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.youtube),
                                contentDescription = ""
                            )
                        }
                    }
                    item{
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.netflix),
                                contentDescription = ""
                            )
                        }
                    }
                    item{
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.spotify),
                                contentDescription = ""
                            )
                        }
                    }
                    item{
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.hbo),
                                contentDescription = ""
                            )
                        }
                    }
                    item{
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.tienda),
                                contentDescription = ""
                            )
                        }
                    }
                    item{
                        val interactionMenu = remember { MutableInteractionSource() }
                        val isFocusedMenu = interactionMenu.collectIsFocusedAsState()
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable(interactionSource = interactionMenu)
                                .background(Color.DarkGray)
                                .clickable(interactionSource = interactionMenu, indication = null)
                                {
                                    navController.navigate("menu")
                                },
                            contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.menu),
                                contentDescription = ""
                            )
                        }
                    }
                }
            }
            item {
                Text(
                    text = "Entradas",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .focusable()
                        .padding(16.dp)
                ){
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            //contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.hdmi),
                                contentDescription = "",
                                alignment = Alignment.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "Puerto HDMI-1",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            //contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.hdmi),
                                contentDescription = "",
                                alignment = Alignment.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "Puerto HDMI-2",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                            //contentAlignment = Alignment.Center
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.hdmi),
                                contentDescription = "",
                                alignment = Alignment.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "Puerto HDMI-3",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.DarkGray),
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.hdmi),
                                contentDescription = "",
                                alignment = Alignment.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "Puerto HDMI-4",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                            )
                        }
                    }
                    item {
                        val interactionPantalla = remember { MutableInteractionSource() }
                        val isFocusedPantalla = interactionPantalla.collectIsFocusedAsState()
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable(interactionSource = interactionPantalla)
                                .background(Color.DarkGray)
                                .clickable(interactionSource = interactionPantalla,
                                    indication = null)
                                {
                                    navController.navigate("salvapantallas")
                                },
                        ){
                            Image(
                                painter = painterResource(id = R.drawable.pantalla),
                                contentDescription = "",
                                alignment = Alignment.Center,
                                modifier = Modifier.size(width = 200.dp, height = 80.dp)
                                    .align(Alignment.BottomEnd)
                                    .padding(bottom = 15.dp)
                            )
                            Text(
                                text = "Salvapantallas",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                            )
                        }
                    }
                }
            }
            item {
                Text(
                    text = "Recomendados",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
            item{
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .focusable()
                        .padding(16.dp)
                ){
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.thebatman),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "The Batman",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.gigantes),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Gigantes de Acero",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.thunderbolts),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Thunderbolts*",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.karatekid),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Karate Kid Leyendas",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.flow),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Flow",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                }
            }
            item {
                Text(
                    text = "Proximamente",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
            item{
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .focusable()
                        .padding(16.dp)
                ){
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.superman),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Superman",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.cuatro),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Los 4 Fantasticos",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .size(200.dp, 120.dp)
                                .padding(8.dp)
                                .border(2.dp, Color.White)
                                .focusable()
                                .background(Color.Black),
                        ){
                            Box(
                                modifier = Modifier
                                    .size(200.dp,85.dp)
                                    .border(2.dp, Color.White)
                                    .fillMaxSize()
                            ){
                                Image(
                                    painter = painterResource(id = R.drawable.jurassic),
                                    contentDescription = "",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                            }
                            Text(
                                text = "Jurassic World",
                                fontSize = 15.sp,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
                                    .align(Alignment.BottomEnd)
                            )
                        }
                    }
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SmartTVProjectTheme {
        //pantallaPrincipal()
    }
}