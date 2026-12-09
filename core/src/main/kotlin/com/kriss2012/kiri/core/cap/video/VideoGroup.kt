package com.kriss2012.kiri.core.cap.video

import com.kriss2012.kiri.core.tool.AgentTool

internal object VideoGroup {
    val tools: List<AgentTool> = listOf(VideoFrames, VideoInfoTool, VideoSave(ask = true), VideoGenerate)
}
