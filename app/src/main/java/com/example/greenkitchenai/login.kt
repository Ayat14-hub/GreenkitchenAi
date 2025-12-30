package com.example.greenkitchenai

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class login : AppCompatActivity() {


    private var isAccountCreated: Boolean = false
    private var savedUsername = ""
    private var savedPassword = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val btnOpenSignIn = findViewById<Button>(R.id.btnSignIn)
        val btnOpenSignUp = findViewById<Button>(R.id.btnc)
        val btnGuestLogin = findViewById<Button>(R.id.btng)


        val signupCard = findViewById<CardView>(R.id.signupCard)
        val etNewUser = findViewById<EditText>(R.id.etNewUser)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etNewPass = findViewById<EditText>(R.id.etNewPass)
        val etConfirmPass = findViewById<EditText>(R.id.etConfirmPass)
        val btnConfirmRegister = findViewById<Button>(R.id.btnConfirmRegister)



        val signInCard = findViewById<CardView>(R.id.signInCard)
        val etLoginUser = findViewById<EditText>(R.id.etMainUser)
        val etLoginPass = findViewById<EditText>(R.id.etMainPass)
        val btnSubmitLogin = findViewById<Button>(R.id.btnSubmitLogin)

        // --- 4. منطق إظهار وإخفاء البطاقات (Cards Visibility) ---

        btnOpenSignIn.setOnClickListener {
            signInCard.visibility = View.VISIBLE
            signupCard.visibility = View.GONE // إخفاء كارد التسجيل إذا كان مفتوحاً
        }

        btnOpenSignUp.setOnClickListener {
            signupCard.visibility = View.VISIBLE
            signInCard.visibility = View.GONE // إخفاء كارد الدخول إذا كان مفتوحاً
        }

        // --- 5. منطق تأكيد التسجيل (داخل بطاقة SignUp) ---
        btnConfirmRegister.setOnClickListener {
            val username = etNewUser.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etNewPass.text.toString()
            val confirmPassword = etConfirmPass.text.toString()

            when {
                username.isEmpty() || email.isEmpty() || password.isEmpty() -> {
                    Toast.makeText(this, "الرجاء ملء جميع الحقول", Toast.LENGTH_SHORT).show()
                }
                password != confirmPassword -> {
                    etConfirmPass.error = "كلمات المرور غير متطابقة!"
                }
                else -> {
                    // حفظ البيانات في الذاكرة مؤقتاً
                    savedUsername = username
                    savedPassword = password
                    isAccountCreated = true

                    signupCard.visibility = View.GONE
                    Toast.makeText(this, "تم إنشاء الحساب بنجاح! يمكنك الدخول الآن", Toast.LENGTH_LONG).show()
                }
            }
        }


        btnSubmitLogin.setOnClickListener {
            val inputUser = etLoginUser.text.toString().trim()
            val inputPass = etLoginPass.text.toString()

            if (!isAccountCreated) {
                Toast.makeText(this, "لا يوجد حساب مسجل، قم بإنشاء حساب أولاً", Toast.LENGTH_SHORT).show()
            } else {

                if (inputUser == savedUsername && inputPass == savedPassword) {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "اسم المستخدم أو كلمة المرور غير صحيحة", Toast.LENGTH_SHORT).show()
                }
            }
        }


        btnGuestLogin.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
