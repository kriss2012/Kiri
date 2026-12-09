package com.kriss2012.kiri.core.cap.transcribe

import com.kriss2012.kiri.core.tool.AgentTool

internal object TranscribeGroup {
    val tools: List<AgentTool> = listOf(AudioTranscribe)
}
