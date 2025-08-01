package com.example.chatbot

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    val messageList by lazy {
        mutableStateListOf<MessageModel>()
    }

    fun sendMessage(question : String){


        val generativeModel = Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel("gemini-2.5-flash")

        // Provide a prompt that contains text
        //val prompt = "Write a story about a magic backpack."

// To generate text output, call generateContent with the text input
        viewModelScope.launch {

            //print(response.text)
            messageList.add(MessageModel(question, "user"))

            val response = generativeModel.generateContent(question)

            messageList.add(MessageModel(response.text.toString(), "model"))
           // Log.i("Test Message", response.text.toString())

        }


    }
}