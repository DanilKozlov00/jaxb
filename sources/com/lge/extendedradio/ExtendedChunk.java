package com.lge.extendedradio;

import android.hardware.radio.RadioManager;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedChunk {
    private boolean mIsCompleted;
    private RadioManager.ProgramInfo mRemoved;
    private RadioManager.ProgramInfo mUpdated;

    public ExtendedChunk(boolean isCompleted, RadioManager.ProgramInfo updatedProgramInfo, RadioManager.ProgramInfo removedProgramInfo) {
        this.mIsCompleted = isCompleted;
        this.mUpdated = updatedProgramInfo;
        this.mRemoved = removedProgramInfo;
    }

    public boolean isCompleted() {
        return this.mIsCompleted;
    }

    public RadioManager.ProgramInfo getUpdatedProgramInfo() {
        return this.mUpdated;
    }

    public RadioManager.ProgramInfo getRmovedProgramInfo() {
        return this.mRemoved;
    }
}
