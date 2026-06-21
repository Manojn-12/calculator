package com.example.calc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var previousCalculationTextView: TextView
    private lateinit var resultTextView: TextView

    private var firstNumber = 0.0
    private var operation = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        previousCalculationTextView = findViewById(R.id.previousCalculationTextView)
        resultTextView = findViewById(R.id.resultTextView)

        val btn0: Button = findViewById(R.id.btn0)
        val btn1: Button = findViewById(R.id.btn1)
        val btn2: Button = findViewById(R.id.btn2)
        val btn3: Button = findViewById(R.id.btn3)
        val btn4: Button = findViewById(R.id.btn4)
        val btn5: Button = findViewById(R.id.btn5)
        val btn6: Button = findViewById(R.id.btn6)
        val btn7: Button = findViewById(R.id.btn7)
        val btn8: Button = findViewById(R.id.btn8)
        val btn9: Button = findViewById(R.id.btn9)

        val add: Button = findViewById(R.id.btnPlus)
        val sub: Button = findViewById(R.id.btnMinus)
        val mul: Button = findViewById(R.id.btnMultiply)
        val div: Button = findViewById(R.id.btnDivide)

        val equals: Button = findViewById(R.id.btnEquals)
        val clear: Button = findViewById(R.id.btnClear)
        val backspace: Button = findViewById(R.id.btnBackspace)

        val dot: Button = findViewById(R.id.btnDot)
        val percent: Button = findViewById(R.id.btnPercent)

        btn0.setOnClickListener {appendNumber("0")}
        btn1.setOnClickListener {appendNumber("1")}
        btn2.setOnClickListener {appendNumber("2")}
        btn3.setOnClickListener {appendNumber("3")}
        btn4.setOnClickListener {appendNumber("4")}
        btn5.setOnClickListener {appendNumber("5")}
        btn6.setOnClickListener {appendNumber("6")}
        btn7.setOnClickListener {appendNumber("7")}
        btn8.setOnClickListener {appendNumber("8")}
        btn9.setOnClickListener {appendNumber("9")}
        dot.setOnClickListener {appendNumber(".")}

        add.setOnClickListener {setOperation("+")}
        sub.setOnClickListener {setOperation("-")}
        mul.setOnClickListener {setOperation("*")}
        div.setOnClickListener {setOperation("/")}
        percent.setOnClickListener {setOperation("%")}

        equals.setOnClickListener {calculateResult()}
        clear.setOnClickListener {clearCalculation()}

        backspace.setOnClickListener {deleteNum()}
        }

    private fun appendNumber(number: String) {
        if (isNewOperation) {
            resultTextView.text = number
            isNewOperation = false
        }
        else {
            resultTextView.text = "${resultTextView.text}$number"
        }
    }

    private fun setOperation(op: String) {
        if (!isNewOperation) {
            firstNumber = resultTextView.text.toString().toDouble()
            operation = op
            isNewOperation = true
            previousCalculationTextView.text = "$firstNumber $operation"
            resultTextView.text = "0"
        }
    }

    private fun calculateResult() {
        try{
            val secondNumber: Double = resultTextView.text.toString().toDouble()
            val result: Double = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> firstNumber / secondNumber
                "%" -> firstNumber % secondNumber
                else -> throw IllegalArgumentException("Invalid operation")
            }
            resultTextView.text = result.toString()
            previousCalculationTextView.text = "$firstNumber $operation $secondNumber ="
            isNewOperation = true
        }
        catch (e: Exception) {
            resultTextView.text = "Error"
        }

    }

    private fun clearCalculation() {
        resultTextView.text = "0"
        previousCalculationTextView.text = ""
        isNewOperation = true
        firstNumber = 0.0
    }
    private fun deleteNum() {
        if (resultTextView.text.isNotEmpty() && resultTextView.text != "0.0" && resultTextView.text != "Error") {
            resultTextView.text=resultTextView.text.dropLast(1)
        }
        else{
            Toast.makeText(this,"Invalid Operation",Toast.LENGTH_SHORT).show()
        }
    }

}