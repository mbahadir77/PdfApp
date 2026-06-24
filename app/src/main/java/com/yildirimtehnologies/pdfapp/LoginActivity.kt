package com.yildirimtehnologies.pdfapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yildirimtehnologies.pdfapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    // ViewBinding zırhını tanımlıyoruz
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Tasarımı (XML) kod dünyasına şişiriyoruz
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🚀 GİRİŞ YAP BUTONUNA TIKLAMA GÖREVİ
        binding.btnLogin.setOnClickListener {

            // Hedefimizi (Niyetimizi) belirliyoruz: Buradan çık, MainActivity'e git!
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // ÇOK KRİTİK BİR HAMLE: finish()
            // Kullanıcı giriş yaptıktan sonra telefonun "Geri" tuşuna basarsa
            // tekrar Login ekranına DÖNMEMESİ lazım. Bu komut, Login ekranını arkamızda patlatır/yok eder.
            finish()
        }

        // İleride "Kayıt Ol" (tvSignUp) yazısına tıklandığında RegisterActivity'e gitme kodunu da buraya ekleyeceğiz.
    }
}