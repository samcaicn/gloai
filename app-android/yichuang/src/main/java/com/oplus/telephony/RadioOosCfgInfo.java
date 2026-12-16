package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioOosCfgInfo implements Parcelable {
    public static final Parcelable.Creator<RadioOosCfgInfo> CREATOR = new Parcelable.Creator<RadioOosCfgInfo>() { // from class: com.oplus.telephony.RadioOosCfgInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioOosCfgInfo createFromParcel(Parcel in) {
            return new RadioOosCfgInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioOosCfgInfo[] newArray(int size) {
            return new RadioOosCfgInfo[size];
        }
    };
    private int mInactiveGmssScanTimer;
    private int mInactiveGmssSleepTimer;
    private int mInactiveModeState;
    private int mInactiveNwselOosTimer;
    private int mInactiveSnifferTimer;
    private int mOosCfgOption;
    private int mRecoveryThreshold;
    private int mRecoveryTimerLv1;
    private int mRecoveryTimerLv2;
    private int mRecoveryTimerLv3;
    private int mRecoveryTimerLv4;
    private int mRecoveryTimerLv5;
    private boolean mSbpEnable;

    public RadioOosCfgInfo(int oosCfgOption) {
        this.mOosCfgOption = oosCfgOption;
    }

    public RadioOosCfgInfo(boolean enable, int oosCfgOption) {
        this.mSbpEnable = enable;
        this.mOosCfgOption = oosCfgOption;
    }

    public boolean getSbpEnable() {
        return this.mSbpEnable;
    }

    public void setSbpEnable(boolean enable) {
        this.mSbpEnable = enable;
    }

    public int getOption() {
        return this.mOosCfgOption;
    }

    public void setOption(int cfgOption) {
        this.mOosCfgOption = cfgOption;
    }

    public void setInactiveModeCfg(int recoveryThreshold, int inactiveNwselOosTimer, int inactiveSnifferTimer, int inactiveGmssScanTimer, int inactiveGmssSleepTimer) {
        this.mRecoveryThreshold = recoveryThreshold;
        this.mInactiveNwselOosTimer = inactiveNwselOosTimer;
        this.mInactiveSnifferTimer = inactiveSnifferTimer;
        this.mInactiveGmssScanTimer = inactiveGmssScanTimer;
        this.mInactiveGmssSleepTimer = inactiveGmssSleepTimer;
    }

    public void setRecoveryTimerCfg(int recoveryTimerLv1, int recoveryTimerLv2, int recoveryTimerLv3, int recoveryTimerLv4, int recoveryTimerLv5) {
        this.mRecoveryTimerLv1 = recoveryTimerLv1;
        this.mRecoveryTimerLv2 = recoveryTimerLv2;
        this.mRecoveryTimerLv3 = recoveryTimerLv3;
        this.mRecoveryTimerLv4 = recoveryTimerLv4;
        this.mRecoveryTimerLv5 = recoveryTimerLv5;
    }

    public int getRecoveryThreshold() {
        return this.mRecoveryThreshold;
    }

    public int getInactiveNwselOosTimer() {
        return this.mInactiveNwselOosTimer;
    }

    public int getInactiveSnifferTimer() {
        return this.mInactiveSnifferTimer;
    }

    public int getInactiveModeState() {
        return this.mInactiveModeState;
    }

    public void setInactiveModeState(int state) {
        this.mInactiveModeState = state;
    }

    public int getInactiveGmssScanTimer() {
        return this.mInactiveGmssScanTimer;
    }

    public int getInactiveGmssSleepTimer() {
        return this.mInactiveGmssSleepTimer;
    }

    public int getRecoveryTimerLv1() {
        return this.mRecoveryTimerLv1;
    }

    public int getRecoveryTimerLv2() {
        return this.mRecoveryTimerLv2;
    }

    public int getRecoveryTimerLv3() {
        return this.mRecoveryTimerLv3;
    }

    public int getRecoveryTimerLv4() {
        return this.mRecoveryTimerLv4;
    }

    public int getRecoveryTimerLv5() {
        return this.mRecoveryTimerLv5;
    }

    public RadioOosCfgInfo(Parcel in) {
        this.mSbpEnable = in.readBoolean();
        this.mOosCfgOption = in.readInt();
        this.mRecoveryThreshold = in.readInt();
        this.mInactiveNwselOosTimer = in.readInt();
        this.mInactiveSnifferTimer = in.readInt();
        this.mInactiveModeState = in.readInt();
        this.mInactiveGmssScanTimer = in.readInt();
        this.mInactiveGmssSleepTimer = in.readInt();
        this.mRecoveryTimerLv1 = in.readInt();
        this.mRecoveryTimerLv2 = in.readInt();
        this.mRecoveryTimerLv3 = in.readInt();
        this.mRecoveryTimerLv4 = in.readInt();
        this.mRecoveryTimerLv5 = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBoolean(this.mSbpEnable);
        parcel.writeInt(this.mOosCfgOption);
        parcel.writeInt(this.mRecoveryThreshold);
        parcel.writeInt(this.mInactiveNwselOosTimer);
        parcel.writeInt(this.mInactiveSnifferTimer);
        parcel.writeInt(this.mInactiveModeState);
        parcel.writeInt(this.mInactiveGmssScanTimer);
        parcel.writeInt(this.mInactiveGmssSleepTimer);
        parcel.writeInt(this.mRecoveryTimerLv1);
        parcel.writeInt(this.mRecoveryTimerLv2);
        parcel.writeInt(this.mRecoveryTimerLv3);
        parcel.writeInt(this.mRecoveryTimerLv4);
        parcel.writeInt(this.mRecoveryTimerLv5);
    }

    public String toString() {
        return "mSbpEnable = " + this.mSbpEnable + "mOosCfgOption = " + this.mOosCfgOption + "mRecoveryThreshold = " + this.mRecoveryThreshold + "mInactiveNwselOosTimer = " + this.mInactiveNwselOosTimer + "mInactiveSnifferTimer = " + this.mInactiveSnifferTimer + "mInactiveGmssScanTimer = " + this.mInactiveGmssScanTimer + "mInactiveGmssSleepTimer = " + this.mInactiveGmssSleepTimer + "mRecoveryTimerLv1 = " + this.mRecoveryTimerLv1 + "mRecoveryTimerLv2 = " + this.mRecoveryTimerLv2 + "mRecoveryTimerLv3 = " + this.mRecoveryTimerLv3 + "mRecoveryTimerLv4 = " + this.mRecoveryTimerLv4 + "mRecoveryTimerLv5 = " + this.mRecoveryTimerLv5;
    }
}
