package com.kriss2012.kiri

import com.kriss2012.kiri.core.action.ActionExecutor
import com.kriss2012.kiri.core.action.ActionRecorder
import com.kriss2012.kiri.core.action.Origin
import com.kriss2012.kiri.core.action.execution
import com.kriss2012.kiri.core.safety.guard.OperationGuards
import com.kriss2012.kiri.core.model.Part
import com.kriss2012.kiri.core.run.record.RunSink
import com.kriss2012.kiri.core.tool.ToolDispatcher
import com.kriss2012.kiri.core.tool.ToolExecution

/** 设备测试里直接做一个工具调用:和产品一样经执行入口(不配确认关卡,不等锁屏)。 */
suspend fun ToolDispatcher.runAction(call: Part.ToolCall): ToolExecution =
    ActionExecutor(this, OperationGuards(), null, gate = {}, recorder = ActionRecorder(RunSink.NONE)).run(call, Origin.Model(0)).execution()
