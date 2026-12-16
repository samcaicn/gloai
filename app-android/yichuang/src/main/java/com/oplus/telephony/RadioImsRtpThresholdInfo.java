package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioImsRtpThresholdInfo implements Parcelable {
    public static final Parcelable.Creator<RadioImsRtpThresholdInfo> CREATOR = new Parcelable.Creator<RadioImsRtpThresholdInfo>() { // from class: com.oplus.telephony.RadioImsRtpThresholdInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpThresholdInfo createFromParcel(Parcel in) {
            return new RadioImsRtpThresholdInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpThresholdInfo[] newArray(int size) {
            return new RadioImsRtpThresholdInfo[size];
        }
    };
    private int mLteStartTh;
    private int mLteStartTime;
    private int mLteStopTh;
    private int mLteStopTime;
    private int mNrStartTh;
    private int mNrStartTime;
    private int mNrStopTh;
    private int mNrStopTime;
    private int mReason;

    public RadioImsRtpThresholdInfo(int reason, int lteStartTh, int lteStopTh, int nrStartTh, int nrStopTh, int lteStartTime, int lteStopTime, int nrStartTime, int nrStopTime) {
        this.mReason = reason;
        this.mLteStartTh = lteStartTh;
        this.mLteStopTh = lteStopTh;
        this.mNrStartTh = nrStartTh;
        this.mNrStopTh = nrStopTh;
        this.mLteStartTime = lteStartTime;
        this.mLteStopTime = lteStopTime;
        this.mNrStartTime = nrStartTime;
        this.mNrStopTime = nrStopTime;
    }

    protected RadioImsRtpThresholdInfo(Parcel in) {
        this.mReason = in.readInt();
        this.mLteStartTh = in.readInt();
        this.mLteStopTh = in.readInt();
        this.mNrStartTh = in.readInt();
        this.mNrStopTh = in.readInt();
        this.mLteStartTime = in.readInt();
        this.mLteStopTime = in.readInt();
        this.mNrStartTime = in.readInt();
        this.mNrStopTime = in.readInt();
    }

    public int getReason() {
        return this.mReason;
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

    public int getLteStartTime() {
        return this.mLteStartTime;
    }

    public int getLteStopTime() {
        return this.mLteStopTime;
    }

    public int getNrStartTime() {
        return this.mNrStartTime;
    }

    public int getNrStopTime() {
        return this.mNrStopTime;
    }

    public String toString() {
        return "reason:" + this.mReason;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mReason);
        parcel.writeInt(this.mLteStartTh);
        parcel.writeInt(this.mLteStopTh);
        parcel.writeInt(this.mNrStartTh);
        parcel.writeInt(this.mNrStopTh);
        parcel.writeInt(this.mLteStartTime);
        parcel.writeInt(this.mLteStopTime);
        parcel.writeInt(this.mNrStartTime);
        parcel.writeInt(this.mNrStartTime);
    }
}
