package com.example.mydictionaryapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydictionaryapp.model.DictionaryData
import com.example.mydictionaryapp.model.RetrofitInstance
import kotlinx.coroutines.launch

class DictionaryViewModel: ViewModel(){

    var isloading by mutableStateOf(false)
        private set

    var wordData by mutableStateOf<DictionaryData?>(null)
        private set

    fun searchWord(word: String){
        if(word.isBlank()) {
            wordData = null
            return
        }
        viewModelScope.launch {
            isloading = true
            try {
                val response = RetrofitInstance.api.getWordMeaning(word)
                wordData = response.firstOrNull()
            }
            catch (e: Exception){
                wordData = null
            }
            isloading = false
        }
    }

}