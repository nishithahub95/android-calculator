package com.example.calculator

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.icu.text.DecimalFormat
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var mainBinding: ActivityMainBinding  //for viewbinding ,now we van interact with ui without using findviewbyId
    var  number:String?=null
    var firstNumber:Double=0.0
    var lastNumber:Double=0.0
    var status:String?=null
    var  operator:Boolean=false
    val myFormatter=DecimalFormat("######.######")
    var history:String=""
    var currentResult:String=""
    var dotController:Boolean=true
    var equalController:Boolean=false
    lateinit var sharedPreferences: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mainBinding=ActivityMainBinding.inflate(layoutInflater)
        val view=mainBinding.root
        enableEdgeToEdge()
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        mainBinding.textResult.text="0"
        mainBinding.btnZero.setOnClickListener{
            onNumberClicked("0")
        }
        mainBinding.btnOne.setOnClickListener{
            onNumberClicked("1")
        }
        mainBinding.btnTwo.setOnClickListener{
            onNumberClicked("2")
        }
        mainBinding.btnThree.setOnClickListener{
            onNumberClicked("3")
        }
        mainBinding.btnFour.setOnClickListener{
            onNumberClicked("4")
        }
        mainBinding.btnFive.setOnClickListener{
            onNumberClicked("5")
        }
        mainBinding.btnSix.setOnClickListener{
            onNumberClicked("6")
        }
        mainBinding.btnSeven.setOnClickListener{
            onNumberClicked("7")
        }
        mainBinding.btnEight.setOnClickListener{
            onNumberClicked("8")
        }
        mainBinding.btnNine.setOnClickListener{
            onNumberClicked("9")
        }
        mainBinding.btnAc.setOnClickListener{
            onBtnAcClicked()
        }
        mainBinding.btnDel.setOnClickListener{
         number?.let {
             if(it.length==1){
                 onBtnAcClicked()
             }
             else{
                 number=it.substring(0,it.length-1)
                 mainBinding.textResult.text=number
                 dotController=!number!!.contains(".")
             }

         }
        }
        mainBinding.btnPlus.setOnClickListener{
            history=mainBinding.textViewHistory.text.toString()
            currentResult=mainBinding.textResult.text.toString()
            mainBinding.textViewHistory.text=history.plus(currentResult).plus("+")
if(operator) {
    when (status) {
        "multiplication" -> multple()
        "division" -> divide()
        "subtraction" -> minus()
        "addition" -> plus()
        else -> firstNumber = mainBinding.textResult.text.toString().toDouble()

    }
}
     status="addition"
     operator=false
     number=null
            dotController=true

}

        mainBinding.btnMulti.setOnClickListener{
            history=mainBinding.textViewHistory.text.toString()
            currentResult=mainBinding.textResult.text.toString()
            mainBinding.textViewHistory.text=history.plus(currentResult).plus("*")
            if(operator) {
                when (status) {
                    "multiplication" -> multple()
                    "division" -> divide()
                    "subtraction" -> minus()
                    "addition" -> plus()
                    else -> firstNumber = mainBinding.textResult.text.toString().toDouble()

                }
            }
            status="multiplication"
            operator=false
            number=null
            dotController=true
        }

        mainBinding.btnDevide.setOnClickListener{
            history=mainBinding.textViewHistory.text.toString()
            currentResult=mainBinding.textResult.text.toString()
            mainBinding.textViewHistory.text=history.plus(currentResult).plus("/")
            if(operator) {
                when (status) {
                    "multiplication" -> multple()
                    "division" -> divide()
                    "subtraction" -> minus()
                    "addition" -> plus()
                    else -> firstNumber = mainBinding.textResult.text.toString().toDouble()

                }
            }
            status="division"
            operator=false
            number=null
            dotController=true
        }
        mainBinding.btnMinus.setOnClickListener{
            history=mainBinding.textViewHistory.text.toString()
            currentResult=mainBinding.textResult.text.toString()
            mainBinding.textViewHistory.text=history.plus(currentResult).plus("-")
            if(operator) {
                when (status) {
                    "multiplication" -> multple()
                    "division" -> divide()
                    "subtraction" -> minus()
                    "addition" -> plus()
                    else -> firstNumber = mainBinding.textResult.text.toString().toDouble()

                }
            }
            status="subtraction"
            operator=false
            number=null
            dotController=true
        }
        mainBinding.btnDot.setOnClickListener{
if(dotController){
    number=if(number==null){
        ".0"
    }else if(equalController){
        if(mainBinding.textResult.text.toString().contains(".")){
            mainBinding.textResult.text.toString()
        }else{
            mainBinding.textResult.text.toString().plus(".")
        }
    }

    else{
        "$number."
    }
    mainBinding.textResult.text=number
}
    dotController=false


        }
        mainBinding.btnEqual.setOnClickListener{
            history=mainBinding.textViewHistory.text.toString()
            currentResult=mainBinding.textResult.text.toString()

            if(operator) {
                when (status) {
                    "multiplication" -> multple()
                    "division" -> divide()
                    "subtraction" -> minus()
                    "addition" -> plus()
                    else -> firstNumber = mainBinding.textResult.text.toString().toDouble()

                }
                mainBinding.textViewHistory.text=history.plus(currentResult).plus("=").plus(mainBinding.textResult.text.toString())
            }
            operator=false
            equalController=true
        }
        mainBinding.toolbar.setOnMenuItemClickListener{item->
            when(item.itemId){
                   R.id.settings_item->{
                       val intent=Intent(this@MainActivity,changeThemeActivity::class.java)
                       startActivity(intent)
                       return@setOnMenuItemClickListener true
                   }
                else ->return@setOnMenuItemClickListener false
            }

        }
    }

    override fun onResume() {
        super.onResume()
        sharedPreferences=this.getSharedPreferences("Dark Theme",Context.MODE_PRIVATE)
        val isDarkTheme=sharedPreferences.getBoolean("switch",false)
        if(isDarkTheme){
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        }
        else{
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }

    override fun onPause() {
        super.onPause()
        sharedPreferences=this.getSharedPreferences("calculation",Context.MODE_PRIVATE)
        val editor=sharedPreferences.edit()
        val resultToSave=mainBinding.textResult.text.toString()
        val historyToSave=mainBinding.textViewHistory.text.toString()
        val numberToSave=number
        val statusToSave=status
        val operatorToSave=operator
        val dotToSave=dotController
        val equalToSave=equalController
        val firstNumberToSave=firstNumber.toString()
        val lastNumberToSave=lastNumber.toString()

        editor.putString("result",resultToSave)
        editor.putString("history",historyToSave)
        editor.putString("number",numberToSave)
        editor.putString("status",statusToSave)
        editor.putBoolean("operator",operatorToSave)
        editor.putBoolean("dot",dotToSave)
        editor.putBoolean("equal",equalToSave)
        editor.putString("first",firstNumberToSave)
        editor.putString("last",lastNumberToSave)
        editor.apply()
    }

    override fun onStart() {
        super.onStart()
        sharedPreferences=this.getSharedPreferences("calculation",Context.MODE_PRIVATE)
        mainBinding.textResult.text=sharedPreferences.getString("result","0")
        mainBinding.textViewHistory.text=sharedPreferences.getString("history","")
        number=sharedPreferences.getString("number",null)
        status=sharedPreferences.getString("status",null)
        operator=sharedPreferences.getBoolean("operator",false)
        dotController=sharedPreferences.getBoolean("dot",true)
        equalController=sharedPreferences.getBoolean("equal",false)
        firstNumber=sharedPreferences.getString("first","0,0")!!.toDouble()
        lastNumber=sharedPreferences.getString("last","0.0")!!.toDouble()

    }

    fun onNumberClicked(clickedNumber :String){
  if(number==null){
      number=clickedNumber
  }else if(equalController){
   number=   if(dotController){
          clickedNumber
      }else{
          mainBinding.textResult.text.toString().plus(clickedNumber)
      }
      firstNumber=number!!.toDouble()
      lastNumber=0.0
      status=null
      mainBinding.textViewHistory.text=""
  }

  else{
      number+=clickedNumber
  }
        mainBinding.textResult.text=number
        operator=true
        equalController=false
    }
    fun plus(){
        lastNumber=mainBinding.textResult.text.toString().toDouble()
        firstNumber+=lastNumber
        mainBinding.textResult.text= myFormatter.format(firstNumber)

    }
    fun minus(){
        lastNumber=mainBinding.textResult.text.toString().toDouble()
        firstNumber-=lastNumber
        mainBinding.textResult.text= myFormatter.format(firstNumber)

    }
    fun multple(){
        lastNumber=mainBinding.textResult.text.toString().toDouble()
        firstNumber*=lastNumber
        mainBinding.textResult.text= myFormatter.format(firstNumber)

    }
    fun divide(){
        lastNumber=mainBinding.textResult.text.toString().toDouble()
        if(lastNumber==0.0){
            Toast.makeText(applicationContext,"divider can't be zero",Toast.LENGTH_SHORT).show()
        }
        firstNumber/=lastNumber
        mainBinding.textResult.text= myFormatter.format(firstNumber)

    }
    fun onBtnAcClicked(){
number=null
        status=null
        firstNumber=0.0
        lastNumber=0.0
        mainBinding.textResult.text="0"
        mainBinding.textViewHistory.text=""
        dotController=true
        equalController=false
    }
}