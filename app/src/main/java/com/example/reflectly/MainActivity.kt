package com.example.reflectly

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels

class MainActivity : ComponentActivity() {
    private lateinit var editText: EditText
    private lateinit var saveButton: Button
    private lateinit var clearButton: Button
    private lateinit var emojiButtonJoyful: Button
    private lateinit var emojiButtonExcited: Button
    private lateinit var emojiButtonContent: Button
    private lateinit var emojiButtonAngry: Button
    private lateinit var emojiButtonSad: Button


    private val pastExperienceViewModel: PastExperienceViewModel by viewModels() // ViewModel initialization

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI elements
        editText = findViewById(R.id.editText)
        saveButton = findViewById(R.id.saveLinearLayout)
        clearButton = findViewById(R.id.clearLinearLayout)
        emojiButtonJoyful = findViewById(R.id.emojiButtonJoyful)
        emojiButtonExcited = findViewById(R.id.emojiButtonExcited)
        emojiButtonContent = findViewById(R.id.emojiButtonContent)
        emojiButtonAngry = findViewById(R.id.emojiButtonAngry)
        emojiButtonSad = findViewById(R.id.emojiButtonSad)




        // Set up Save Button
        saveButton.setOnClickListener {
            val userInput = editText.text.toString()
            val selectedEmoji = getSelectedEmoji()

            if (userInput.isNotEmpty() && selectedEmoji != null) {
                // Save user input and emoji in ViewModel
                pastExperienceViewModel.save(userInput, selectedEmoji)
                editText.text.clear()

                resetEmojiSelection()

                Toast.makeText(this, "Entry Saved!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Please enter your experience and choose an emoji",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Set up Clear Button
        clearButton.setOnClickListener {
            // Clear user input and reset emoji
            editText.text.clear()
            resetEmojiSelection()
            Toast.makeText(this, "Input Cleared!", Toast.LENGTH_SHORT).show()
        }

        // Set up emoji buttons
        emojiButtonJoyful.setOnClickListener { setEmoji("😊") }
        emojiButtonExcited.setOnClickListener { setEmoji("😆") }
        emojiButtonContent.setOnClickListener { setEmoji("😌") }
        emojiButtonAngry.setOnClickListener { setEmoji("😡") }
        emojiButtonSad.setOnClickListener { setEmoji("😔") }
    }


    private fun getSelectedEmoji(): String? {
        // Return the selected emoji based on the button clicked
        return when {
            emojiButtonJoyful.isSelected -> "😊"
            emojiButtonExcited.isSelected -> "😆"
            emojiButtonContent.isSelected -> "😌"
            emojiButtonAngry.isSelected -> "😡"
            emojiButtonSad.isSelected -> "😔"
            else -> null
        }
    }

    private fun setEmoji(emoji: String) {
        // Set the selected emoji
        resetEmojiSelection()
        when (emoji) {
            "😊" -> emojiButtonJoyful.isSelected = true
            "😆" -> emojiButtonExcited.isSelected = true
            "😌" -> emojiButtonContent.isSelected = true
            "😡" -> emojiButtonAngry.isSelected = true
            "😔" -> emojiButtonSad.isSelected = true
        }
    }

    private fun resetEmojiSelection() {
        // Reset the selected state of all emoji buttons
        emojiButtonJoyful.isSelected = false
        emojiButtonExcited.isSelected = false
        emojiButtonContent.isSelected = false
        emojiButtonAngry.isSelected = false
        emojiButtonSad.isSelected = false
    }
}