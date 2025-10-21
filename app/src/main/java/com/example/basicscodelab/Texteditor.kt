package com.example.basicscodelab


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.FormatBold
import androidx.compose.material.icons.filled.FormatItalic
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.ButtonDefaults



@OptIn(ExperimentalMaterial3Api::class)
@Composable


fun NotepadScreen(navController: NavController, name: String?, modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    var textSize by remember { mutableStateOf(16.sp) }
    var textStyle by remember { mutableStateOf(TextStyle(fontSize = textSize, color= Color.White)) }


    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Yellow,
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                title = { Text("TextEditor") },

                navigationIcon = {
                    IconButton(onClick = { navController.navigate("home") }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Exit App"
                        )
                    }
                },

                actions = {
                    IconButton(onClick = {
                        textSize = (textSize.value - 2).coerceAtLeast(8f).sp
                        textStyle = textStyle.copy(fontSize = textSize)}) {
                        Icon(
                            imageVector = Icons.Default.Remove,
                            contentDescription = "minus icon"
                        )
                    }
                    IconButton(onClick = {textSize = (textSize.value + 2).coerceAtLeast(8f).sp
                        textStyle = textStyle.copy(fontSize = textSize)})   {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Plus icon"
                        )
                    }
                    IconButton(onClick = { textStyle= if (textStyle.fontStyle == FontStyle.Italic){
                        textStyle.copy(fontStyle = FontStyle.Normal)
                    } else {
                        textStyle.copy(fontStyle = FontStyle.Italic)}
                    } )
                    {
                        Icon(
                            imageVector = Icons.Default.FormatItalic,
                            contentDescription = "itallic icon"
                        )
                    }
                    IconButton(onClick = { textStyle= if (textStyle.fontWeight == FontWeight.Bold){
                        textStyle.copy(fontWeight = FontWeight.Normal)
                    } else {
                        textStyle.copy(fontWeight = FontWeight.Bold)}
                    })
                    {
                        Icon(
                            imageVector = Icons.Default.FormatBold,
                            contentDescription = "bold icon"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.Black)
                .padding(innerPadding)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                SelectionContainer(
                    modifier = Modifier.weight(1f)

                ){
                    TextField(
                        value = text,
                        onValueChange = { newText ->
                            text = newText
                        },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        placeholder = { Text("Start typing...") },
                        textStyle = textStyle,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent
                        )

                    )
                }
            }

        }
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Button(
                onClick = { text="" },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .width(80.dp)
                    .height(100.dp),
                shape= RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow)

            ) {
                Text("+", color = Color.Black, fontSize=40.sp)
            }
        }
    }
}





@Preview(showBackground = true)
@Composable
fun NotepadScreenPreview() {
    MaterialTheme {

        NotepadScreen(navController = rememberNavController(), name = null)
    }
}
