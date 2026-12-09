package com.kriss2012.kiri.cap.sandbox

import com.kriss2012.kiri.core.workspace.NioFdSys
import com.kriss2012.kiri.core.workspace.WorkspaceFileGate

/** JVM 测试里的关口(按路径的近似;手机上是 AndroidFdSys.gate)。 */
internal val JVM_GATE = WorkspaceFileGate(NioFdSys)
