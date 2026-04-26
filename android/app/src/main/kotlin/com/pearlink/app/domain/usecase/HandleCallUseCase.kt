package com.pearlink.app.domain.usecase

import javax.inject.Inject

class HandleCallUseCase @Inject constructor() {
    fun answerCall(callId: String): Result<Unit> {
        return Result.success(Unit)
    }

    fun rejectCall(callId: String): Result<Unit> {
        return Result.success(Unit)
    }

    fun endCall(callId: String): Result<Unit> {
        return Result.success(Unit)
    }
}
