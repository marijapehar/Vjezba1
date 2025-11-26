package ba.sum.fsre.vjezba1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class LoginActivity : AppCompatActivity() {

    private val allowedUsers = mapOf(
        "student" to "1234",
        "marko" to "lozinka",
        "ana" to "pass123"
    )

    override fun onCreate(savedInstanceState: Bundle?) {

        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvError = findViewById<TextView>(R.id.tvError)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (allowedUsers.containsKey(username) && allowedUsers[username] == password) {
                val intent = Intent(this, WelcomeActivity::class.java)
                intent.putExtra("username", username)
                startActivity(intent)
            } else {
                tvError.text = "Pogrešno korisničko ime ili lozinka!"
            }
        }
    }
}
