package com.example.mybookshelf.screens.home

import androidx.lifecycle.ViewModel

class HomeViewModel: ViewModel() {
    fun getNameCleared(oldName: String): String {
        val listParts = oldName.split("@")
        return listParts[0]
    }
}