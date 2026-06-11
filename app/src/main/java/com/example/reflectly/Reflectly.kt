package com.example.reflectly
import java.text.SimpleDateFormat
import java.util.*

data class PastEntry(val experience: String, val date: String, val emoji: String)

class PastExperienceHandler {
    private val pastExperiences =
        mutableListOf<PastEntry>()  // Store the history of past experiences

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
            pastExperiences.add(entry)
            println("Entry saved on $date with emoji $emoji!")
        } else {
            println("Please enter both your feelings and choose an emoji.")
        }
    }

    // Clear the last input (reset to empty state)
    fun clear() {
        println("Input cleared!")
    }

    // Show the past experiences
    fun seePastExperience() {
        if (pastExperiences.isEmpty()) {
            println("No past entries saved yet.")
        } else {
            println("Past Entries:")
            // Display all past entries with the date, emoji, and experience
            for (entry in pastExperiences) {
                println("Date: ${entry.date}, Emoji: ${entry.emoji}, Experience: ${entry.experience}")
            }
        }
    }
}