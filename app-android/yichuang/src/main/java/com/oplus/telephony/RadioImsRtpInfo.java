package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioImsRtpInfo implements Parcelable {
    public static final Parcelable.Creator<RadioImsRtpInfo> CREATOR = new Parcelable.Creator<RadioImsRtpInfo>() { // from class: com.oplus.telephony.RadioImsRtpInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpInfo createFromParcel(Parcel in) {
            return new RadioImsRtpInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpInfo[] newArray(int size) {
            return new RadioImsRtpInfo[size];
        }
    };
    private int mInfo;
    private int mRedunStatus;

    public RadioImsRtpInfo(int redunStatus, int info) {
        this.mRedunStatus = redunStatus;
        this.mInfo = info;
    }

    protected RadioImsRtpInfo(Parcel in) {
        this.mRedunStatus = in.readInt();
        this.mInfo = in.readInt();
    }

    public int getRedunStatus() {
        return this.mRedunStatus;
    }

    public int getInfo() {
        return this.mInfo;
    }

    public String toString() {
        return "redunStatus:" + this.mRedunStatus + ", info:" + this.mInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mRedunStatus);
        parcel.writeInt(this.mInfo);
    }
}
