package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioImsRtpControlInfo implements Parcelable {
    public static final Parcelable.Creator<RadioImsRtpControlInfo> CREATOR = new Parcelable.Creator<RadioImsRtpControlInfo>() { // from class: com.oplus.telephony.RadioImsRtpControlInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpControlInfo createFromParcel(Parcel in) {
            return new RadioImsRtpControlInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpControlInfo[] newArray(int size) {
            return new RadioImsRtpControlInfo[size];
        }
    };
    private int mReason;
    private int mResult;

    public RadioImsRtpControlInfo(int reason, int result) {
        this.mReason = reason;
        this.mResult = result;
    }

    protected RadioImsRtpControlInfo(Parcel in) {
        this.mReason = in.readInt();
        this.mResult = in.readInt();
    }

    public int getReason() {
        return this.mReason;
    }

    public int getResult() {
        return this.mResult;
    }

    public String toString() {
        return "reason:" + this.mReason + ", result:" + this.mResult;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mReason);
        parcel.writeInt(this.mResult);
    }
}
