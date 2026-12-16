package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class ImsRtpMediaCapabilityRedunInfo implements Parcelable {
    public static final Parcelable.Creator<ImsRtpMediaCapabilityRedunInfo> CREATOR = new Parcelable.Creator<ImsRtpMediaCapabilityRedunInfo>() { // from class: com.oplus.telephony.ImsRtpMediaCapabilityRedunInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpMediaCapabilityRedunInfo createFromParcel(Parcel in) {
            return new ImsRtpMediaCapabilityRedunInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpMediaCapabilityRedunInfo[] newArray(int size) {
            return new ImsRtpMediaCapabilityRedunInfo[size];
        }
    };
    boolean mIsMediaQualityCheckEnabled;
    boolean mIsValidRsrpThreshold;
    private int mLteStartTh;
    private int mLteStopTh;
    private int mNrStartTh;
    private int mNrStopTh;
    private int mReason;
    private int mSubId;

    public ImsRtpMediaCapabilityRedunInfo(int subId, int reason, boolean isMediaQualityCheckEnabled, boolean isValidRsrpThreshold, int lteStartTh, int lteStopTh, int nrStartTh, int nrStopTh) {
        this.mSubId = subId;
        this.mReason = reason;
        this.mIsMediaQualityCheckEnabled = isMediaQualityCheckEnabled;
        this.mIsValidRsrpThreshold = isValidRsrpThreshold;
        this.mLteStartTh = lteStartTh;
        this.mLteStopTh = lteStopTh;
        this.mNrStartTh = nrStartTh;
        this.mNrStopTh = nrStopTh;
    }

    protected ImsRtpMediaCapabilityRedunInfo(Parcel in) {
        this.mSubId = in.readInt();
        this.mReason = in.readInt();
        this.mIsMediaQualityCheckEnabled = in.readBoolean();
        this.mIsValidRsrpThreshold = in.readBoolean();
        this.mLteStartTh = in.readInt();
        this.mLteStopTh = in.readInt();
        this.mNrStartTh = in.readInt();
        this.mNrStopTh = in.readInt();
    }

    public int getSubId() {
        return this.mSubId;
    }

    public int getReason() {
        return this.mReason;
    }

    public boolean getMediaQualityCheckEnabled() {
        return this.mIsMediaQualityCheckEnabled;
    }

    public boolean getValidRsrpThreshold() {
        return this.mIsValidRsrpThreshold;
    }

    public int getLteStartTh() {
        return this.mLteStartTh;
    }

    public int getLteStopTh() {
        return this.mLteStopTh;
    }

    public int getNrStartTh() {
        return this.mNrStartTh;
    }

    public int getNrStopTh() {
        return this.mNrStopTh;
    }

    public String toString() {
        return "subId=" + this.mSubId + ", reason=" + this.mReason;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSubId);
        parcel.writeInt(this.mReason);
        parcel.writeBoolean(this.mIsMediaQualityCheckEnabled);
        parcel.writeBoolean(this.mIsValidRsrpThreshold);
        parcel.writeInt(this.mLteStartTh);
        parcel.writeInt(this.mLteStopTh);
        parcel.writeInt(this.mNrStartTh);
        parcel.writeInt(this.mNrStopTh);
    }
}
