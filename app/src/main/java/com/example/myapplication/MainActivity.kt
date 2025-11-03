package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.log

class MainActivity : AppCompatActivity() {

    lateinit var txtBody:TextView
    lateinit var btnCancel:Button
    lateinit var btnSubmit:Button
    lateinit var txtEdit: EditText
    lateinit var radioGroup: RadioGroup
    lateinit var CBOMusic: CheckBox
    lateinit var CBOGame: CheckBox
    lateinit var CBOArt: CheckBox
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtBody=findViewById(R.id.txtBody)
        btnCancel=findViewById(R.id.btnCancel)
        btnSubmit=findViewById(R.id.btnSubmit)
        txtEdit=findViewById(R.id.txtEdit)
        radioGroup=findViewById(R.id.radioGroupSection)
        CBOMusic=findViewById(R.id.CBOMusic)
        CBOGame=findViewById(R.id.CBOGame)
        CBOArt=findViewById(R.id.CBOArt)

        btnCancel.setOnClickListener {
            txtBody.setText("")
            txtEdit.setText("")
            radioGroup.clearCheck()
            Toast.makeText(this,"Clear!!!", Toast.LENGTH_LONG).show()
        }
        btnSubmit.setOnClickListener {
            val str=txtEdit.text.toString()

            if (str.isEmpty()){
                txtEdit.error="Please type your message"
            }

            else {
                txtBody.text = str
                val radioBtnID=radioGroup.checkedRadioButtonId
                var section="No selected section"
                if(radioBtnID!=-1){
                    val radioBtn=findViewById<RadioButton>(radioBtnID)
                    section="L5DC Section:"+radioBtn.text.toString()
                }
                Toast.makeText(this, "Your Choosed section:$section", Toast.LENGTH_SHORT).show()

                Log.d("Submit","***$str")

                val strBuilder= StringBuilder()
                if (CBOMusic.isChecked){
                    strBuilder.append(CBOMusic.text.toString()+"\n")
                }
                if (CBOGame.isChecked){
                    strBuilder.append(CBOGame.text.toString()+"\n")
                }
                if (CBOArt.isChecked){
                    strBuilder.append(CBOArt.text.toString()+"\n")
                }
                showAlert(strBuilder.toString())

//                Toast.makeText(this,"You Choose:$strBuilder", Toast.LENGTH_LONG).show()

//                intent = Intent(this, EntryActivity::class.java)
//                intent.putExtra("msg",str)
//                intent.putExtra("id",100)
//                startActivity(intent)
//                finish()
            }
        }





    }

    private fun showAlert() {
        TODO("Not yet implemented")
    }
}

private fun MainActivity.showAlert(selectedClub: kotlin.String) {
    val temp = if (selectedClub.isEmpty()) "No Club" else selectedClub
    val alert = AlertDialog.Builder(this,)
    alert.setTitle("Joined Club")
        .setMessage(temp)
        .setCancelable(false)
        .setPositiveButton("Ok") { dialog, _ ->
            Toast.makeText(this, "Click from ok dialog", Toast.LENGTH_LONG).show()
            dialog.dismiss()
        }
    val alertDialog=alert.create()
    alertDialog.show()
}
