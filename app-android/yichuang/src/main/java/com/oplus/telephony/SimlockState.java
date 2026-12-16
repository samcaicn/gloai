package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SimlockState {
    public byte mLockState;
    public byte mStateAfterPolicy;
    public byte mStateBeforePolicy;

    public SimlockState(byte stateBeforePolicy, byte stateAfterPolicy, byte lockState) {
        this.mStateBeforePolicy = stateBeforePolicy;
        this.mStateAfterPolicy = stateAfterPolicy;
        this.mLockState = lockState;
    }

    public String toString() {
        return "[" + ((int) this.mStateBeforePolicy) + " " + ((int) this.mStateAfterPolicy) + " " + ((int) this.mLockState) + "]";
    }
}
