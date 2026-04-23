package com.example.mdk_03_block_2

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class RegistrationFragment : Fragment() {

    private lateinit var loginEdit: EditText
    private lateinit var passwordEdit: EditText
    private lateinit var regBtn: Button
    private lateinit var prefs: SharedPreferences
    private lateinit var rootView: View

    companion object {
        private const val PREFS_NAME = "geometry_app"
        private const val KEY_LOGIN = "login"
        private const val KEY_PASSWORD = "password"

        // правильные данные для входа
        private const val VALID_LOGIN = "ects"
        private const val VALID_PASSWORD = "ects2026"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        rootView = inflater.inflate(R.layout.fragment_registration, container, false)

        loginEdit = rootView.findViewById(R.id.login)
        passwordEdit = rootView.findViewById(R.id.password)
        regBtn = rootView.findViewById(R.id.reg_btn)

        prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        loadSavedCredentials()

        regBtn.setOnClickListener {
            handleLogin()
        }

        return rootView
    }

    private fun loadSavedCredentials() {
        val savedLogin = prefs.getString(KEY_LOGIN, "")
        val savedPassword = prefs.getString(KEY_PASSWORD, "")

        if (!savedLogin.isNullOrEmpty()) {
            loginEdit.setText(savedLogin)
        }

        if (!savedPassword.isNullOrEmpty()) {
            passwordEdit.setText(savedPassword)
        }
    }

    private fun handleLogin() {
        val login = loginEdit.text.toString().trim()
        val password = passwordEdit.text.toString().trim()

        if (login.isEmpty() || password.isEmpty()) {
            showSnackbar("Введите логин и пароль")
            return
        }

        if (login == VALID_LOGIN && password == VALID_PASSWORD) {
            saveCredentials(login, password)
            openMainFragment()
        } else {
            showSnackbar("Неверный логин или пароль")
        }
    }

    private fun saveCredentials(login: String, password: String) {
        prefs.edit()
            .putString(KEY_LOGIN, login)
            .putString(KEY_PASSWORD, password)
            .apply()
    }

    private fun openMainFragment() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, MainFragment())
            .commit()
    }

    private fun showSnackbar(message: String) {
        val snackbar = Snackbar.make(rootView, message, Snackbar.LENGTH_LONG)
        snackbar.setAction("Ок") {
            snackbar.dismiss()
        }
        snackbar.show()
    }
}