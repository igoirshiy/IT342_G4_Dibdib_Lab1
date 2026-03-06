import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        val etUsername = findViewById<EditText>(R.id.RegUsername)
        val etEmail = findViewById<EditText>(R.id.setRegEmail)
        val etPassword = findViewById<EditText>(R.id.setRegPassword)
        val btnRegister = findViewById<Button>(R.id.sbtnRegister)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty() || username.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    SupabaseClient.client.auth.signUpWith(Email) {
                        this.email = email
                        this.password = password
                        data = buildMap {
                            put("username", username)
                            // Extracting first and last name from username or adding fields if necessary
                            // For now, let's just pass the username as both if we don't have separate fields
                            // However, the web app HAS separate fields.
                            // Looking at the mobile RegisterActivity, it only has username, email, password.
                            // I'll put the username as first_name for now to avoid nulls if the trigger requires them.
                            put("first_name", username) 
                            put("last_name", "")
                        }
                    }
                    Toast.makeText(this@RegisterActivity, "Registration Successful! Please check your email.", Toast.LENGTH_LONG).show()
                    finish()
                } catch (e: Exception) {
                    Toast.makeText(this@RegisterActivity, "Registration Failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
