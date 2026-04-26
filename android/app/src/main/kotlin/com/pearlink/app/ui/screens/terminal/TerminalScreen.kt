package com.pearlink.app.ui.screens.terminal

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pearlink.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TerminalScreen(
    onBack: () -> Unit,
    viewModel: TerminalViewModel = hiltViewModel()
) {
    val output by viewModel.output.collectAsState()
    val isConnected by viewModel.isConnected.collectAsState()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val cursorAlpha by rememberInfiniteTransition(label = "cursor").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(500, easing = LinearEasing), RepeatMode.Reverse),
        label = "cursorBlink"
    )

    LaunchedEffect(output.size) {
        if (output.isNotEmpty()) {
            listState.animateScrollToItem(output.lastIndex)
        }
    }

    val terminalBg = Color(0xFF0B0F14)

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = terminalBg,
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(
                                        if (isConnected) StatusConnected else StatusDisconnected,
                                        shape = CircleShape
                                    )
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("SSH Terminal", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.width(6.dp))
                            Text("🔒", fontSize = 12.sp) // TLS indicator
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = TextPrimary)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = terminalBg)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                // Terminal output with glass border
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF0D1117))
                        .border(0.5.dp, GlassBorder, RoundedCornerShape(16.dp))
                ) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        contentPadding = PaddingValues(vertical = 4.dp)
                    ) {
                        items(output) { line ->
                            Text(
                                text = parseAnsiString(line),
                                fontFamily = JetBrainsMono,
                                fontSize = 13.sp,
                                lineHeight = 20.sp,
                                modifier = Modifier.padding(vertical = 1.dp)
                            )
                        }

                        item {
                            Text(
                                text = "█",
                                color = StatusConnected.copy(alpha = cursorAlpha),
                                fontFamily = JetBrainsMono,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                // Input bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(GlassPrimary)
                        .border(0.5.dp, GlassBorder, RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("$ ", color = StatusConnected, fontFamily = JetBrainsMono, fontSize = 14.sp)

                    TextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        modifier = Modifier.weight(1f),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = StatusConnected,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontFamily = JetBrainsMono,
                            fontSize = 14.sp
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = {
                            viewModel.sendCommand(inputText)
                            inputText = ""
                        }),
                        placeholder = {
                            Text("Enter command...", color = TextMuted, fontFamily = JetBrainsMono, fontSize = 14.sp)
                        }
                    )

                    IconButton(onClick = {
                        viewModel.sendCommand(inputText)
                        inputText = ""
                    }) {
                        Icon(Icons.AutoMirrored.Filled.Send, "Send", tint = PearLime)
                    }
                }

                Spacer(Modifier.navigationBarsPadding())
            }
        }
    }
}

fun parseAnsiString(input: String): AnnotatedString {
    return buildAnnotatedString {
        var i = 0
        var currentColor = Color.White
        while (i < input.length) {
            if (i + 1 < input.length && input[i] == '\u001B' && input[i + 1] == '[') {
                val end = input.indexOf('m', i)
                if (end != -1) {
                    val code = input.substring(i + 2, end)
                    currentColor = when (code) {
                        "0" -> Color.White
                        "31" -> Color(0xFFFF6B6B)
                        "32" -> Color(0xFF39FF14)
                        "33" -> Color(0xFFFFAA00)
                        "34" -> Color(0xFF45B7D1)
                        "35" -> Color(0xFFF093FB)
                        "36" -> Color(0xFF4ECDC4)
                        "1" -> Color.White
                        else -> currentColor
                    }
                    i = end + 1
                    continue
                }
            }
            withStyle(SpanStyle(color = currentColor)) {
                append(input[i])
            }
            i++
        }
    }
}
