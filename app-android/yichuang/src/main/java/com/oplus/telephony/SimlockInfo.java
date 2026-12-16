package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SimlockInfo {
    public byte mDeviceLockState;
    public int mFeature;
    public int mLockInfo;
    public byte mLockType;
    public int mOperatorId;

    public SimlockInfo(byte lockType, byte deviceLockState, int operatorId, int feature, int lockInfo) {
        this.mLockType = lockType;
        this.mDeviceLockState = deviceLockState;
        this.mOperatorId = operatorId;
        this.mFeature = feature;
        this.mLockInfo = lockInfo;
    }

    public String toString() {
        return "[" + ((int) this.mLockType) + " " + ((int) this.mDeviceLockState) + " " + this.mOperatorId + " " + this.mFeature + " " + this.mLockInfo + "]";
    }
}
