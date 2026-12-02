package com.example.mybookshelf.screens.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel: ViewModel() {
    //Getter
    private val _userName = MutableLiveData<String>()
    val userName: LiveData<String> = _userName

    // Getter
    private val _password = MutableLiveData<String>()
    val password: LiveData<String> = _password

    // Setter
    fun onLoginChange(userName:String, password:String) {
        _userName.value = userName
        _password.value = password
    }
}