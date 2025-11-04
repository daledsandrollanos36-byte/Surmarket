package bo.edu.uajms.sistemasbermejo.programacionmovil.llanosdaledsandro.surmarket

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class RegistrarFragmento : Fragment() {
    // Variables de los controles
    private lateinit var ETXUser: EditText
    private lateinit var ETXcorreo: EditText
    private lateinit var ETXcontra: EditText
    private lateinit var ETXUcombre: EditText
    private lateinit var ETXUcelular: EditText
    private lateinit var BTNRegistrase: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureEvents()
    }
    private fun initializeViews(view: View) {
        ETXUser = view.findViewById(R.id.ETXUser)
        ETXcorreo = view.findViewById(R.id.ETXcorreo)
        ETXcontra = view.findViewById(R.id.ETXcontra)
        ETXUcombre = view.findViewById(R.id.ETXUcombre)
        ETXUcelular = view.findViewById(R.id.ETXUcelular)
        BTNRegistrase = view.findViewById(R.id.BTNRegistrase)
    }

    private fun configureEvents() {
        BTNRegistrase.setOnClickListener {
            registerUser()
        }
    }
    private fun registerUser() {
        val user = ETXUser.text.toString()
        val email = ETXcorreo.text.toString()
        val password = ETXcontra.text.toString()
        val fullName = ETXUcombre.text.toString()
        val phone = ETXUcelular.text.toString()

        if (validateFields(user, email, password, fullName, phone)) {
            val isRegistrationSuccessful = simulateRegistration(user, email)

            if (isRegistrationSuccessful) {
                Toast.makeText(context, getString(R.string.registrationSuccess), Toast.LENGTH_LONG).show()
                clearFields()
            } else {
                Toast.makeText(context, getString(R.string.registrationFailed), Toast.LENGTH_LONG).show()
            }
        } else {
            Toast.makeText(context, getString(R.string.validationError), Toast.LENGTH_SHORT).show()
        }
    }
    private fun validateFields(user: String, email: String, password: String, fullName: String, phone: String): Boolean {
        var isCorrect = true
        val userRegex = Regex("^[a-zA-Z0-9_]+$")

        if (user.isEmpty()) {
            ETXUser.error = getString(R.string.userError)
            isCorrect = false
        } else if (!user.matches(userRegex)) {
            ETXUser.error = getString(R.string.userFormatError)
            isCorrect = false
        }
        else {
            ETXUser.error = null
        }
        if (email.isEmpty()) {
            ETXcorreo.error = getString(R.string.emailEmptyError)
            isCorrect = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            ETXcorreo.error = getString(R.string.emailFormatError)
            isCorrect = false
        } else {
            ETXcorreo.error = null
        }
        if (password.isEmpty()) {
            ETXcontra.error = getString(R.string.passwordError)
            isCorrect = false
        } else {
            ETXcontra.error = null
        }
        val nameRegex = Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")

        if (fullName.isEmpty()) {
            ETXUcombre.error = getString(R.string.nameerror)
            isCorrect = false
        } else if (!fullName.matches(nameRegex)) {
            ETXUcombre.error = getString(R.string.fullNameFormatError)
            isCorrect = false
        } else {
            ETXUcombre.error = null
        }
        val phoneRegex = Regex("^[0-9]+$")
        if (phone.isEmpty()) {
            ETXUcelular.error = getString(R.string.phoneError)
            isCorrect = false
        } else if (!phone.matches(phoneRegex)) {
            ETXUcelular.error = getString(R.string.phoneFormatError)
            isCorrect = false
        } else {
            ETXUcelular.error = null
        }

        return isCorrect
    }
    private fun simulateRegistration(us: String, email: String): Boolean {
        return us != "test"
    }

    private fun clearFields() {
        ETXUser.setText("")
        ETXcorreo.setText("")
        ETXcontra.setText("")
        ETXUcombre.setText("")
        ETXUcelular.setText("")
        ETXUser.requestFocus()
    }
}