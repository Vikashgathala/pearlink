package com.pearlink.app.ui.screens.terminal

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class TerminalViewModel @Inject constructor() : ViewModel() {
    private val _output = MutableStateFlow(
        listOf(
            "\u001B[32m$ \u001B[0mWelcome to PearLink SSH Terminal",
            "\u001B[32m$ \u001B[0mConnected to user@linux-pc",
            ""
        )
    )
    val output: StateFlow<List<String>> = _output

    private val _isConnected = MutableStateFlow(true)
    val isConnected: StateFlow<Boolean> = _isConnected

    fun sendCommand(command: String) {
        if (command.isBlank()) return
        val current = _output.value.toMutableList()
        current.add("\u001B[32m$ \u001B[0m$command")

        // Simulate responses
        when {
            command == "ls" -> {
                current.add("Desktop  Documents  Downloads  Music  PearLink  Pictures  Videos")
            }
            command == "pwd" -> {
                current.add("/home/user")
            }
            command == "whoami" -> {
                current.add("user")
            }
            command.startsWith("echo ") -> {
                current.add(command.removePrefix("echo "))
            }
            command == "clear" -> {
                _output.value = listOf("")
                return
            }
            command == "exit" -> {
                current.add("Connection closed.")
                _isConnected.value = false
            }
            else -> {
                current.add("\u001B[33m$command: command output would appear here\u001B[0m")
            }
        }
        current.add("")
        _output.value = current
    }
}
