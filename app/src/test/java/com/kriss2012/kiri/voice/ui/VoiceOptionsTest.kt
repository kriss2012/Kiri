package com.kriss2012.kiri.voice.ui

import com.kriss2012.kiri.settings.Provider
import com.kriss2012.kiri.settings.ProviderConfig
import com.kriss2012.kiri.voice.model.RealtimeBinding
import com.kriss2012.kiri.voice.model.RealtimeProtocol
import com.kriss2012.kiri.voice.model.SttBinding
import com.kriss2012.kiri.voice.model.SttProtocol
import com.kriss2012.kiri.voice.model.SttSelectionController
import com.kriss2012.kiri.voice.model.VoiceAccount
import com.kriss2012.kiri.voice.model.VoiceCapability
import com.kriss2012.kiri.voice.model.VoiceCatalogSnapshot
import com.kriss2012.kiri.voice.model.VoiceModel
import com.kriss2012.kiri.voice.model.VoiceModelRef
import com.kriss2012.kiri.voice.model.VoiceService
import com.kriss2012.kiri.voice.model.VoiceVerification
import com.kriss2012.kiri.voice.model.VoiceVerificationRecord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VoiceOptionsTest {
    private val openai = Provider("p1", "My OpenAI", ProviderConfig.Kind.OpenAiResponses, "https://api.openai.com/v1")
    private val snapshot = VoiceCatalogSnapshot(
        services = listOf(
            SttSelectionController.SYSTEM_STT_SERVICE,
            VoiceService("provider:p1", "p1", VoiceAccount.ExistingProvider("p1")),
            VoiceService("stt-doubao", "Doubao", VoiceAccount.VoiceOwned("s")),
            VoiceService("realtime:a", "Volc call", VoiceAccount.VoiceOwned("r")),
        ),
        models = listOf(
            SttSelectionController.SYSTEM_STT_MODEL,
            VoiceModel("stt-doubao", "doubao", "Doubao Streaming", stt = SttBinding(SttProtocol.DoubaoStreaming)),
            VoiceModel("provider:p1", "gpt-transcribe", "gpt-transcribe", stt = SttBinding(SttProtocol.AudioTranscriptions)),
            VoiceModel("realtime:a", "m", "Volc call", realtime = RealtimeBinding(RealtimeProtocol.VolcDuplex)),
        ),
        verifications = listOf(
            VoiceVerificationRecord(VoiceModelRef("stt-doubao", "doubao", VoiceCapability.STT), VoiceVerification.Verified),
        ),
    )

    @Test fun `stt lists the device first, names chat accounts by their provider name, and adds no duplicate offer`() {
        val choices = voiceOptions(VoiceCapability.STT, snapshot, listOf(openai))
        assertEquals(VoiceSource.Device, choices.first().source)
        val fromAccount = choices.single { it.ref.serviceId == "provider:p1" }
        assertEquals(VoiceSource.ChatAccount("My OpenAI"), fromAccount.source)
        assertNull(fromAccount.offer)
        assertEquals(listOf(VoiceTrait.AfterSpeech), fromAccount.traits)
        val doubao = choices.single { it.ref.serviceId == "stt-doubao" }
        assertTrue(doubao.verified)
        assertEquals(listOf(VoiceTrait.Live), doubao.traits)
    }

    @Test fun `realtime adds the chat account offer as an interruptible in-app choice`() {
        val choices = voiceOptions(VoiceCapability.REALTIME, snapshot, listOf(openai))
        assertEquals(2, choices.size)
        val offer = choices.single { it.ref.serviceId == "provider:p1" }
        assertNotNull(offer.offer)
        assertEquals(openai, offer.provider)
        assertEquals(listOf(VoiceTrait.Interruptible), offer.traits)
        assertEquals(listOf(VoiceTrait.Interruptible), choices.single { it.ref.serviceId == "realtime:a" }.traits)
    }
}
