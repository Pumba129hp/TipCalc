package com.example.tipcalc

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tipcalc.ui.theme.TipCalcTheme

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val sumOfOrder:EditText = findViewById(R.id.sumOfOrder)
        val countOfDishes:EditText = findViewById(R.id.countOfDishes)
        val valueTips:SeekBar = findViewById(R.id.valueTips)
        val discountButtons:RadioGroup = findViewById(R.id.discountButtons)
        val rb0:RadioButton = findViewById(R.id.rb0)
        val rb1:RadioButton = findViewById(R.id.rb1)
        val rb2:RadioButton = findViewById(R.id.rb2)
        val rb3:RadioButton = findViewById(R.id.rb3)

        val tipsAmount:TextView = findViewById(R.id.tipsAmount)
        val moneyWithDiscount:TextView = findViewById(R.id.moneyWithDiscount)
        val moneyTotal:TextView = findViewById(R.id.moneyTotal)

        fun calcall() {

            rb0.isChecked = false
            rb1.isChecked = false
            rb2.isChecked = false
            rb3.isChecked = false

            val sum = sumOfOrder.text.toString().replace(',','.').toDoubleOrNull()
            val dishes = countOfDishes.text.toString().toIntOrNull()

            if(sum == null || sum <= 0.0 || dishes == null || dishes == 0){
                moneyWithDiscount.text = "0"
                moneyTotal.text = "0"
                return
            }

            var discount = 0.0

            if (dishes != null) {
                if (dishes > 10){
                    rb3.isChecked = true
                    discount = 10.0
                }
                else if (dishes >= 6){
                    rb2.isChecked = true
                    discount = 7.0
                }
                else if (dishes >= 3){
                    rb1.isChecked = true
                    discount = 5.0
                }
                else if (dishes >= 1){
                    rb0.isChecked = true
                    discount = 3.0
                }
            }

            val tipPer = valueTips.progress.toDouble()
            tipsAmount.text = tipPer.toString()

            val sumWdisc = sum - sum * (discount / 100.0)
            val finSum = sumWdisc + sumWdisc * (tipPer / 100.0)

            moneyWithDiscount.text = sumWdisc.toString()
            moneyTotal.text = "%.2f".format(finSum)
        }

        //Слушатель на ползунок чаевых
        valueTips.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                calcall()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {} //Начало перетаскивания ползунка
            override fun onStopTrackingTouch(seekBar: SeekBar?) {} //Конец перестакивания ползунка
        })

        //Слушатели на текстовые поля
        sumOfOrder.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                calcall()
            }
        })

        countOfDishes.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                calcall()
            }
        })
    }
}