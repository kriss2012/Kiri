package com.kriss2012.kiri.voice.model

import com.kriss2012.kiri.calls.CallVoiceProfile
import com.kriss2012.kiri.settings.VoiceSettingsState
import com.kriss2012.kiri.voice.BailianRegion
import com.kriss2012.kiri.voice.SpeechChoice

/** Immutable, read-only views used during migration. Secret material remains outside catalog state. */
data class LegacyVoiceSnapshot(
    val speech: LegacySpeechSnapshot = LegacySpeechSnapshot(),
    val tts: VoiceSettingsState = VoiceSettingsState(),
    val realtime: LegacyRealtimeSnapshot = LegacyRealtimeSnapshot(),
)

data class LegacySpeechSnapshot(
    val selection: SpeechChoice = SpeechChoice.Auto,
    val savedChoices: List<SpeechChoice> = emptyList(),
    val doubaoCredentials: VoiceCredentials? = null,
    val bailianCredentials: Map<BailianRegion, VoiceCredentials> = emptyMap(),
)

data class LegacyRealtimeSnapshot(
    val profiles: List<LegacyRealtimeProfileSnapshot> = emptyList(),
    val activeProfileId: String? = null,
)

data class LegacyRealtimeProfileSnapshot(
    val profile: CallVoiceProfile,
    val credentials: VoiceCredentials? = null,
)

fun interface LegacyVoiceSnapshotSource {
    fun readSnapshot(): LegacyVoiceSnapshot
}
