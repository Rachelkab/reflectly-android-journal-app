package com.example.reflectly

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.*

class PastExperienceViewModel : ViewModel() {

    private val _pastExperiences = MutableLiveData<MutableList<PastEntry>>(mutableListOf())
    val pastExperiences: LiveData<MutableList<PastEntry>> get() = _pastExperiences

    // Save a new entry
    fun save(input: String, emoji: String) {
        if (input.isNotEmpty() && emoji.isNotEmpty()) {
            // Get the current date in a readable format
            val dateFormat = SimpleDateFormat("yyyy-MM-dd")
            val date = dateFormat.format(Date())  // Get the current date
            val entry = PastEntry(
                input,
                date,
                emoji
            )  // Create a new PastEntry with the input, date, and emoji

            // Add the new entry to the list of past experiences
            _pastExperiences.value?.add(entry)
            _pastExperiences.postValue(_pastExperiences.value)  // Update the LiveData
        } else {
            println("Please enter both your feelings and choose an emoji.")
        }
    }

    // Clear the last input (reset to empty state)
    fun clear() {
        _pastExperiences.value = mutableListOf()  // Clear all past experiences
    }

    // Show the past experiences
    fun seePastExperience() {
        val experiences = _pastExperiences.value
        if (experiences.isNullOrEmpty()) {
            println("No past entries saved yet.")
        } else {
            println("Past Entries:")
            for (entry in experiences) {
                println("Date: ${entry.date}, Emoji: ${entry.emoji}, Experience: ${entry.experience}")
            }
        }
    }
}