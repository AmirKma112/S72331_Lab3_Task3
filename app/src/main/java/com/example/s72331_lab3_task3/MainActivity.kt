package com.example.s72331_lab3_task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.SeekBar
import com.example.s72331_lab3_task3.databinding.ActivityMainBinding
class MainActivity: AppCompatActivity() {

    // Binding object (generated from activity_main.xml)
    private lateinit var binding: ActivityMainBinding

    // State variables
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false
    private var isShoutMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout using Data Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
    }
        private fun setupListeners() {
            // 1. Text change listener on EditText (NOT a button)
            binding.edtName.addTextChangedListener(object: TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // Not used now, but required by interface
                } override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    currentName = s?.toString()?.trim() ?: ""
                    updateGreeting()
                }

                override fun afterTextChanged(s: Editable?) {
                    // Not used now
                }
            })

            // 2. Checked change listener on Switch (NOT a button)
            binding.switchEnable.setOnCheckedChangeListener {_, isChecked ->
                isGreetingEnabled = isChecked
                updateStatusText()
                updateGreeting()
            }

            // Listener for Shout Mode CheckBox
            binding.checkShout.setOnCheckedChangeListener { _, isChecked ->
                isShoutMode = isChecked  // update state

                if (isShoutMode) {
                    binding.txtGreeting.text =
                        binding.txtGreeting.text.toString().uppercase()
                } else {
                    updateGreeting()
                }
            }

            // SeekBar Listener for Text Size
            binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {

                    // Minimum text size is 12sp
                    val size = if (progress < 12) 12f else progress.toFloat()

                    // Apply the size to the greeting text
                    binding.txtGreeting.textSize = size
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {
                    // Not needed
                }

                override fun onStopTrackingTouch(seekBar: SeekBar?) {
                    // Not needed
                }
            })
        }
        private fun updateStatusText() {
            if (isGreetingEnabled) {
                binding.txtStatus.text = "Greeting is enabled."
            } else {
                binding.txtStatus.text = "Greeting is disabled."
            }
        }
        // Updated to apply shout mode automatically
        private fun updateGreeting() {

        val greeting = when {
            !isGreetingEnabled -> ""
            currentName.isEmpty() -> "Please type your name."
            else -> "Hello, $currentName!"
        }

        // Apply shout mode (uppercase)
        binding.txtGreeting.text =
            if (isShoutMode) greeting.uppercase() else greeting
        }
}