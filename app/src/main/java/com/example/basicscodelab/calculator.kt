package com.example.basicscodelab

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.basicscodelab.ui.theme.BasicsCodelabTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ElevatedButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Color
import com.google.accompanist.flowlayout.FlowRow
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.material3.Divider
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import org.mariuszgromada.math.mxparser.Expression
import org.mariuszgromada.math.mxparser.mXparser
import androidx.navigation.NavController
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material.icons.filled.ExitToApp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Number(navController: NavController, name: String?, modifier: Modifier = Modifier) {

    var displayText by rememberSaveable { mutableStateOf("0") }


    val scientific = listOf(
        "1/x", "x!", "x^y", "√", "log", "ln",
        "sin", "cos", "tan", "arcsin", "arccos", "arctan"
    )
    val expandScientific = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                title = { Text("Calculator") },
                navigationIcon = {
                    IconButton(onClick = {navController.navigate("Home")  }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            tint = Color.White,
                            contentDescription = "exit app"
                        )
                    }
                },

            )
        }
    ) { innerPadding ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(12.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = displayText,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .border(width = 3.dp, color = Color.Gray, shape = RoundedCornerShape(10.dp))
                    .padding(16.dp),
                fontSize = 40.sp,
                textAlign = TextAlign.End,
                color = Color.White
            )


            Button(
                onClick = { expandScientific.value = !expandScientific.value },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Gray,
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(if (expandScientific.value) "▼" else "▲")
            }
            AnimatedVisibility(
                visible = expandScientific.value,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                FlowRow(
                    modifier = Modifier.padding(2.dp),
                    mainAxisSpacing = 8.dp,
                    crossAxisSpacing = 8.dp
                ) {
                    scientific.forEach { value ->
                        ScientificButton(value) {
                            displayText = updateDisplay(displayText, mapScientific(value))
                        }
                    }
                }
            }
            Row {
                Numberbutton("⌫") {
                    if (displayText.isNotEmpty() && displayText != "0") {
                        displayText = displayText.dropLast(1)
                        if (displayText.isEmpty()) displayText = "0"
                    }
                }
                Numberbutton("AC") { displayText = "0" }
                Numberbutton("%") { displayText = updateDisplay(displayText, "%") }
                Numberbutton("/") { displayText = updateDisplay(displayText, "/") }
            }
            Row {
                Numberbutton("7") { displayText = updateDisplay(displayText, "7") }
                Numberbutton("8") { displayText = updateDisplay(displayText, "8") }
                Numberbutton("9") { displayText = updateDisplay(displayText, "9") }
                Numberbutton("×") { displayText = updateDisplay(displayText, "×") }
            }
            Row {
                Numberbutton("4") { displayText = updateDisplay(displayText, "4") }
                Numberbutton("5") { displayText = updateDisplay(displayText, "5") }
                Numberbutton("6") { displayText = updateDisplay(displayText, "6") }
                Numberbutton("-") { displayText = updateDisplay(displayText, "-") }
            }
            Row {
                Numberbutton("1") { displayText = updateDisplay(displayText, "1") }
                Numberbutton("2") { displayText = updateDisplay(displayText, "2") }
                Numberbutton("3") { displayText = updateDisplay(displayText, "3") }
                Numberbutton("+") { displayText = updateDisplay(displayText, "+") }
            }
            Row {
                Numberbutton("()") { displayText = updateParenthesis(displayText)  }
                Numberbutton("0") { displayText = updateDisplay(displayText, "0") }
                Numberbutton(".") { displayText = updateDisplay(displayText, ".") }
                Numberbutton("=") {
                    displayText = try {
                        mXparser.setDegreesMode()

                        val correctedText = autoCloseParentheses(displayText)
                        val result = Expression(correctedText).calculate()
                        if (result.isNaN()) "Error" else result.toString()
                    } catch (e: Exception) {
                        "Error"
                    }
                }
            }
        }
    }
    }




fun updateDisplay(current: String, value: String): String {
    return if (value.endsWith("(")) {
        if (current == "0") value else current + value
    } else {
        if (current == "0") value else current + value
    }
}


fun mapScientific(value: String): String {
    return when (value) {
        "1/x" -> "1/"
        "x!" -> "!"
        "x^y" -> "^"
        "√" -> "sqrt("
        "log" -> "log10("
        "ln" -> "ln("
        "sin" -> "sin("
        "cos" -> "cos("
        "tan" -> "tan("
        "arcsin" -> "arcsin("
        "arccos" -> "arccos("
        "arctan" -> "arctan("
        else -> value
    }
}


fun autoCloseParentheses(input: String): String {
    val openCount = input.count { it == '(' }
    val closeCount = input.count { it == ')' }
    return input + ")".repeat(openCount - closeCount)
}
fun updateParenthesis(current: String): String {
    val openCount = current.count { it == '(' }
    val closeCount = current.count { it == ')' }

    return if (openCount > closeCount) {

        current + ")"
    } else {

        if (current == "0") "(" else current + "("
    }
}
@Composable
fun Numberbutton(
    textButton: String,
    buttonClicked: () -> Unit
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val buttonSize = screenWidth / 4
    val fontSize = (buttonSize.value * 0.3).sp

    Button(
        modifier = Modifier
            .size(buttonSize)
            .padding(4.dp),
        onClick = buttonClicked,
        shape = RoundedCornerShape(12.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Text(text = textButton, fontSize = fontSize, textAlign = TextAlign.Center)
    }
}

@Composable
fun ScientificButton(
    textButton: String,
    buttonClicked: () -> Unit
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val buttonSize = screenWidth / 6
    val fontSize = (buttonSize.value * 0.22).sp

    Button(
        modifier = Modifier
            .width(buttonSize * 1.5f)
            .height(buttonSize * 0.8f)
            .padding(2.dp),
        onClick = buttonClicked,
        shape = RoundedCornerShape(percent = 50),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF7E57C2),
            contentColor = Color.White
        )
    ) {
        Text(text = textButton, fontSize = fontSize, textAlign = TextAlign.Center)
    }
}
