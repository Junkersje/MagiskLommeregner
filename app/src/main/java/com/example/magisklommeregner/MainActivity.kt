package com.example.magisklommeregner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorApp()
        }
    }
}

@Composable
fun CalculatorApp() {

    var resultString by remember { mutableStateOf("0") }
    var lastWasEqual by remember { mutableStateOf(false) }

    val operators = listOf("+", "-", "*", "/", "%", ".")

    // Filters leading 0's
    fun appendNumber(value: String){
        //If showing result, clear
        if (lastWasEqual) {
            resultString = value
            lastWasEqual = false
            return
        }
        resultString = if (resultString == "0") {
            value
        } else {
            resultString + value
        }
    }
    // Filter multiple operators
    fun appendOperator(operator: String) {
        val lastChar = resultString.last().toString()
        resultString = if (lastChar in operators) {
            // Replace last operator
            resultString.dropLast(1) + operator
        } else {
            // Append normally
            resultString + operator
        }
        lastWasEqual = false
    }
    /*
    =============================================================================================
    BEJAMINS UDREGNINGSFUKTIONALITET
    =============================================================================================

fun getResult(expression: String): Int {
    val tokens = tokenizeExpression(expression)
    return evaluateTokens(tokens)
}

fun tokenizeExpression(expression: String): List<String> {
    val regex = Regex("([*+/-])|([0-9]+)")
    return regex.findAll(expression).map { it.value }.toList()
}

fun evaluateTokens(tokens: List<String>): Int {
    val numberStack = Stack<Int>()
    val operatorStack = Stack<Char>()

    for (token in tokens) {
        when {
            token.isNumber() -> numberStack.push(token.toInt())
            token.isOperator() -> {
                while (!operatorStack.isEmpty() && hasHigherPrecedence(operatorStack.peek(), token[0])) {
                    val result = applyOperation(numberStack.pop(), numberStack.pop(), operatorStack.pop())
                    numberStack.push(result)
                }
                operatorStack.push(token[0])
            }
        }
    }

    while (!operatorStack.isEmpty()) {
        val result = applyOperation(numberStack.pop(), numberStack.pop(), operatorStack.pop())
        numberStack.push(result)
    }

    return numberStack.pop()
}

fun String.isNumber() = this.matches(Regex("\\d+"))
fun String.isOperator() = this.matches(Regex("[*+/-]"))
fun hasHigherPrecedence(op1: Char, op2: Char): Boolean {
    if (op1 == '*' || op1 == '/') return true
    if (op2 == '+' || op2 == '-') return true
    return false
}

fun applyOperation(a: Int, b: Int, op: Char): Int {
    return when (op) {
        '+' -> a + b
        '-' -> b - a
        '*' -> a * b
        '/' -> b / a
        else -> throw IllegalArgumentException("Unknown operator: $op")
    }
}
=============================================================================================
     */

    /*
    //============================================================================================
    //BEJAMIN HAR AL UDREGNINGSFUKTIONALITET SÅ DET ER IKKE NØDVENDIGT FOR MIG AT LAVE DET NEDENSTÅENDE
    //============================================================================================
//
//    fun calculatePercentage() {
//        try {
//            val value = resultString.toDouble()
//            resultString = (value / 100).toString()
//        } catch (_: Exception) {
//            resultString = "Error"
//        }
//    }
//
//    fun calculateResult() {
//        try {
//            val expression = resultString
//
//
//            lastWasEqual = true
//        } catch (_: Exception) {
//            resultString = "Error"
//        }
//    }
    //============================================================================================
    //BEJAMIN HAR AL UDREGNINGSFUKTIONALITET SÅ DET ER IKKE NØDVENDIGT FOR MIG AT LAVE DET OVENSTÅENDE
    //============================================================================================
*/
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.Bottom
    ) {

        // Result display
        TextField(
            value = resultString,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textStyle = TextStyle(
                fontSize = 48.sp,
                textAlign = TextAlign.End
            ),
            maxLines = 1
        )

        // Buttons rows

        Row(modifier = Modifier.fillMaxWidth()) {
            CalcButton("AC", { resultString = "0" })
            CalcButton("C", { resultString.dropLast(2) })
            CalcButton("%", { appendOperator("%") })
            CalcButton("/", { appendOperator("/") })
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            CalcButton("7", { appendNumber("7") })
            CalcButton("8", { appendNumber("8") })
            CalcButton("9", { appendNumber("9") })
            CalcButton("*", { appendOperator("*") })
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            CalcButton("4", { appendNumber("4") })
            CalcButton("5", { appendNumber("5") })
            CalcButton("6", { appendNumber("6") })
            CalcButton("-", { appendOperator("-") })
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            CalcButton("1", { appendNumber("1") })
            CalcButton("2", { appendNumber("2") })
            CalcButton("3", { appendNumber("3") })
            CalcButton("+", { appendOperator("+") })
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            CalcButton(
                text = "0",
                onClick = { appendNumber("0") },
                weight = 2f
            )
            CalcButton(".", { appendOperator(".") })
            CalcButton("=", {  })
        }
    }
}

@Composable
fun RowScope.CalcButton(
    text: String,
    onClick: () -> Unit,
    weight: Float = 1f
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .weight(weight)
            .aspectRatio(weight)
            .padding(5.dp),
        shape = CircleShape
    ) {
        Text(
            text = text,
            fontSize = 30.sp
        )
    }
}