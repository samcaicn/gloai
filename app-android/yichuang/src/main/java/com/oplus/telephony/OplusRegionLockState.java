package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRegionLockState implements Parcelable {
    public static final Parcelable.Creator<OplusRegionLockState> CREATOR = new Parcelable.Creator<OplusRegionLockState>() { // from class: com.oplus.telephony.OplusRegionLockState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusRegionLockState createFromParcel(Parcel source) {
            return new OplusRegionLockState(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusRegionLockState[] newArray(int size) {
            return new OplusRegionLockState[size];
        }
    };
    private String mBlacklistMcc;
    private String mBrand;
    private String mMajorVersion;
    private String mMinorVersion;
    private String mOperationType;
    private String mOperator;
    private String mPolicyMask;
    private String mQueryResult;
    private String mRandomString;
    private String mRegion;
    private String mReserveData;
    private int mResult;
    private String mSignature;
    private String mState;
    private String mUpdateResult;

    public OplusRegionLockState() {
    }

    public OplusRegionLockState(Parcel source) {
        this.mRegion = source.readString();
        this.mMajorVersion = source.readString();
        this.mMinorVersion = source.readString();
        this.mBrand = source.readString();
        this.mOperator = source.readString();
        this.mOperationType = source.readString();
        this.mPolicyMask = source.readString();
        this.mBlacklistMcc = source.readString();
        this.mReserveData = source.readString();
        this.mSignature = source.readString();
        this.mState = source.readString();
        this.mRandomString = source.readString();
        this.mQueryResult = source.readString();
        this.mUpdateResult = source.readString();
        this.mResult = source.readInt();
    }

    public String getRegion() {
        return this.mRegion;
    }

    public void setRegion(String region) {
        this.mRegion = region;
    }

    public String getMajorVersion() {
        return this.mMajorVersion;
    }

    public void setMajorVersion(String majorVersion) {
        this.mMajorVersion = majorVersion;
    }

    public String getMinorVersion() {
        return this.mMinorVersion;
    }

    public void setMinorVersion(String minorVersion) {
        this.mMinorVersion = minorVersion;
    }

    public String getBrand() {
        return this.mBrand;
    }

    public void setBrand(String brand) {
        this.mBrand = brand;
    }

    public String getOperator() {
        return this.mOperator;
    }

    public void setOperator(String operator) {
        this.mOperator = operator;
    }

    public String getOperationType() {
        return this.mOperationType;
    }

    public void setOperationType(String operationType) {
        this.mOperationType = operationType;
    }

    public String getPolicyMask() {
        return this.mPolicyMask;
    }

    public void setPolicyMask(String policyMask) {
        this.mPolicyMask = policyMask;
    }

    public String getBlacklistMcc() {
        return this.mBlacklistMcc;
    }

    public void setBlacklistMcc(String blacklistMcc) {
        this.mBlacklistMcc = blacklistMcc;
    }

    public String getReserveData() {
        return this.mReserveData;
    }

    public void setReserveData(String reserveData) {
        this.mReserveData = reserveData;
    }

    public String getSignature() {
        return this.mSignature;
    }

    public void setSignature(String signature) {
        this.mSignature = signature;
    }

    public String getState() {
        return this.mState;
    }

    public void setState(String state) {
        this.mState = state;
    }

    public String getRandomString() {
        return this.mRandomString;
    }

    public void setRandomString(String randomString) {
        this.mRandomString = randomString;
    }

    public String getQueryResult() {
        return this.mQueryResult;
    }

    public void setQueryResult(String queryResult) {
        this.mQueryResult = queryResult;
    }

    public String getUpdateResult() {
        return this.mUpdateResult;
    }

    public void setUpdateResult(String updateResult) {
        this.mUpdateResult = updateResult;
    }

    public int getResult() {
        return this.mResult;
    }

    public void setResult(int result) {
        this.mResult = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mRegion);
        dest.writeString(this.mMajorVersion);
        dest.writeString(this.mMinorVersion);
        dest.writeString(this.mBrand);
        dest.writeString(this.mOperator);
        dest.writeString(this.mOperationType);
        dest.writeString(this.mPolicyMask);
        dest.writeString(this.mBlacklistMcc);
        dest.writeString(this.mReserveData);
        dest.writeString(this.mSignature);
        dest.writeString(this.mState);
        dest.writeString(this.mRandomString);
        dest.writeString(this.mQueryResult);
        dest.writeString(this.mUpdateResult);
        dest.writeInt(this.mResult);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OplusRegionLockState)) {
            return false;
        }
        OplusRegionLockState regionLockState = (OplusRegionLockState) o;
        return Objects.equals(this.mRegion, regionLockState.mRegion) && Objects.equals(this.mMajorVersion, regionLockState.mMajorVersion) && Objects.equals(this.mMinorVersion, regionLockState.mMinorVersion) && Objects.equals(this.mBrand, regionLockState.mBrand) && Objects.equals(this.mOperator, regionLockState.mOperator) && Objects.equals(this.mOperationType, regionLockState.mOperationType) && Objects.equals(this.mPolicyMask, regionLockState.mPolicyMask) && Objects.equals(this.mBlacklistMcc, regionLockState.mBlacklistMcc) && Objects.equals(this.mReserveData, regionLockState.mReserveData) && Objects.equals(this.mSignature, regionLockState.mSignature) && Objects.equals(this.mState, regionLockState.mState);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.mRegion, this.mMajorVersion, this.mMinorVersion, this.mBrand, this.mOperator, this.mOperationType, this.mPolicyMask, this.mBlacklistMcc, this.mReserveData, this.mSignature, this.mState, this.mRandomString, this.mQueryResult, this.mUpdateResult, Integer.valueOf(this.mResult));
    }

    public String toString() {
        return "OplusRegionLockState{mRegion='" + this.mRegion + "', mMajorVersion='" + this.mMajorVersion + "', mMinorVersion='" + this.mMinorVersion + "', mBrand='" + this.mBrand + "', mOperator='" + this.mOperator + "', mOperationType='" + this.mOperationType + "', mPolicyMask='" + this.mPolicyMask + "', mBlacklistMcc='" + this.mBlacklistMcc + "', mReserveData='" + this.mReserveData + "', mSignature='" + this.mSignature + "', mState='" + this.mState + "', mRandomString='" + this.mRandomString + "', mQueryResult='" + this.mQueryResult + "', mUpdateResult='" + this.mUpdateResult + "', mResult=" + this.mResult + '}';
    }
}
