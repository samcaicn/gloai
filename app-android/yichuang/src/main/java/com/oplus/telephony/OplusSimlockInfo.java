package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSimlockInfo implements Parcelable {
    public static final Parcelable.Creator<OplusSimlockInfo> CREATOR = new Parcelable.Creator<OplusSimlockInfo>() { // from class: com.oplus.telephony.OplusSimlockInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusSimlockInfo createFromParcel(Parcel source) {
            return new OplusSimlockInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusSimlockInfo[] newArray(int size) {
            return new OplusSimlockInfo[size];
        }
    };
    public static final int INVALID_VALUE = -1;
    private String mActivatedTime;
    private String mComboType;
    private int mCurrentAttempts;
    private int mDeviceLockState;
    private String mFeature;
    private int mLockInstruction;
    private int mLockType;
    private int mMaxAttempts;
    private int mOperator;
    private String mServerInteractionTime;
    private int mSyncLockDataFailType;
    private int mSyncLockDataResult;

    public OplusSimlockInfo() {
        this.mOperator = -1;
        this.mLockType = -1;
        this.mLockInstruction = -1;
        this.mDeviceLockState = -1;
        this.mSyncLockDataResult = -1;
        this.mSyncLockDataFailType = -1;
    }

    public OplusSimlockInfo(Parcel source) {
        this.mOperator = -1;
        this.mLockType = -1;
        this.mLockInstruction = -1;
        this.mDeviceLockState = -1;
        this.mSyncLockDataResult = -1;
        this.mSyncLockDataFailType = -1;
        this.mOperator = source.readInt();
        this.mLockType = source.readInt();
        this.mLockInstruction = source.readInt();
        this.mDeviceLockState = source.readInt();
        this.mMaxAttempts = source.readInt();
        this.mCurrentAttempts = source.readInt();
        this.mSyncLockDataResult = source.readInt();
        this.mSyncLockDataFailType = source.readInt();
        this.mComboType = source.readString();
        this.mFeature = source.readString();
        this.mServerInteractionTime = source.readString();
        this.mActivatedTime = source.readString();
    }

    public int getOperator() {
        return this.mOperator;
    }

    public void setOperator(int operator) {
        this.mOperator = operator;
    }

    public int getLockType() {
        return this.mLockType;
    }

    public void setLockType(int lockType) {
        this.mLockType = lockType;
    }

    public int getLockInstruction() {
        return this.mLockInstruction;
    }

    public void setLockInstruction(int instruction) {
        this.mLockInstruction = instruction;
    }

    public int getDeviceLockState() {
        return this.mDeviceLockState;
    }

    public void setDeviceLockState(int deviceLockState) {
        this.mDeviceLockState = deviceLockState;
    }

    public int getMaxAttempts() {
        return this.mMaxAttempts;
    }

    public void setMaxAttempts(int maxAttempts) {
        this.mMaxAttempts = maxAttempts;
    }

    public int getCurrentAttempts() {
        return this.mCurrentAttempts;
    }

    public void setCurrentAttempts(int currentAttempts) {
        this.mCurrentAttempts = currentAttempts;
    }

    public int getSyncLockDataResult() {
        return this.mSyncLockDataResult;
    }

    public void setSyncLockDataResult(int syncLockDataResult) {
        this.mSyncLockDataResult = syncLockDataResult;
    }

    public int getSyncLockDataFailType() {
        return this.mSyncLockDataFailType;
    }

    public void setSyncLockDataFailType(int syncLockDataFailType) {
        this.mSyncLockDataFailType = syncLockDataFailType;
    }

    public String getComboType() {
        return this.mComboType;
    }

    public void setComboType(String comboType) {
        this.mComboType = comboType;
    }

    public String getFeature() {
        return this.mFeature;
    }

    public void setFeature(String feature) {
        this.mFeature = feature;
    }

    public String getServerInteractionTime() {
        return this.mServerInteractionTime;
    }

    public void setServerInteractionTime(String serverInteractionTime) {
        this.mServerInteractionTime = serverInteractionTime;
    }

    public String getActivatedTime() {
        return this.mActivatedTime;
    }

    public void setActivatedTime(String activatedTime) {
        this.mActivatedTime = activatedTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mOperator);
        dest.writeInt(this.mLockType);
        dest.writeInt(this.mLockInstruction);
        dest.writeInt(this.mDeviceLockState);
        dest.writeInt(this.mMaxAttempts);
        dest.writeInt(this.mCurrentAttempts);
        dest.writeInt(this.mSyncLockDataResult);
        dest.writeInt(this.mSyncLockDataFailType);
        dest.writeString(this.mComboType);
        dest.writeString(this.mFeature);
        dest.writeString(this.mServerInteractionTime);
        dest.writeString(this.mActivatedTime);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof OplusSimlockInfo)) {
            return false;
        }
        OplusSimlockInfo simlockInfo = (OplusSimlockInfo) object;
        return this.mOperator == simlockInfo.mOperator && this.mLockType == simlockInfo.mLockType && this.mLockInstruction == simlockInfo.mLockInstruction && this.mDeviceLockState == simlockInfo.mDeviceLockState && this.mMaxAttempts == simlockInfo.mMaxAttempts && this.mCurrentAttempts == simlockInfo.mCurrentAttempts && this.mSyncLockDataResult == simlockInfo.mSyncLockDataResult && this.mSyncLockDataFailType == simlockInfo.mSyncLockDataFailType && Objects.equals(this.mComboType, simlockInfo.mComboType) && Objects.equals(this.mFeature, simlockInfo.mFeature) && Objects.equals(this.mServerInteractionTime, simlockInfo.mServerInteractionTime) && Objects.equals(this.mActivatedTime, simlockInfo.mActivatedTime);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.mOperator), Integer.valueOf(this.mLockType), Integer.valueOf(this.mLockInstruction), Integer.valueOf(this.mDeviceLockState), Integer.valueOf(this.mMaxAttempts), Integer.valueOf(this.mCurrentAttempts), Integer.valueOf(this.mSyncLockDataResult), Integer.valueOf(this.mSyncLockDataFailType), this.mComboType, this.mFeature, this.mServerInteractionTime, this.mActivatedTime);
    }

    public String toString() {
        return "OplusSimlockInfo{mOperator=" + this.mOperator + ", mLockType=" + this.mLockType + ", mLockInstruction=" + this.mLockInstruction + ", mDeviceLockState=" + this.mDeviceLockState + ", mMaxAttempts=" + this.mMaxAttempts + ", mCurrentAttempts=" + this.mCurrentAttempts + ", mSyncLockDataResult=" + this.mSyncLockDataResult + ", mSyncLockDataFailType=" + this.mSyncLockDataFailType + ", mComboType='" + this.mComboType + "', mFeature='" + this.mFeature + "', mServerInteractionTime='" + this.mServerInteractionTime + "', mActivatedTime='" + this.mActivatedTime + "'}";
    }
}
