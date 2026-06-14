package com.tiyu.app.services.voice

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object VoiceEventBus {
    private val _events = MutableSharedFlow<VoiceEvent>(extraBufferCapacity = 32)
    val events: SharedFlow<VoiceEvent> = _events.asSharedFlow()

    fun emit(event: VoiceEvent) {
        _events.tryEmit(event)
    }
}

sealed class VoiceEvent {
    data class Command(val command: VoiceCommandManager.VoiceCommand) : VoiceEvent()
    data class Status(val message: String) : VoiceEvent()
}
