package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPingpong4g5DetectConfig implements Parcelable {
    public static final Parcelable.Creator<RadioPingpong4g5DetectConfig> CREATOR = new Parcelable.Creator<RadioPingpong4g5DetectConfig>() { // from class: com.oplus.telephony.RadioPingpong4g5DetectConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPingpong4g5DetectConfig createFromParcel(Parcel in) {
            return new RadioPingpong4g5DetectConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPingpong4g5DetectConfig[] newArray(int size) {
            return new RadioPingpong4g5DetectConfig[size];
        }
    };
    public int mCountInT1;
    public int mNrRsrpTh;
    public int mNrRsrqTh;
    public int mPcellRsrpTh;
    public int mPcellRsrqTh;
    public int mRedirRsrpTh;
    public int mRedirRsrqTh;
    public int mT1;
    public int mT2;

    public RadioPingpong4g5DetectConfig(Parcel in) {
        this.mPcellRsrpTh = in.readInt();
        this.mPcellRsrqTh = in.readInt();
        this.mNrRsrpTh = in.readInt();
        this.mNrRsrqTh = in.readInt();
        this.mT1 = in.readInt();
        this.mT2 = in.readInt();
        this.mCountInT1 = in.readInt();
        this.mRedirRsrpTh = in.readInt();
        this.mRedirRsrqTh = in.readInt();
    }

    public String toString() {
        return "[" + this.mPcellRsrpTh + " " + this.mPcellRsrqTh + " " + this.mNrRsrpTh + " " + this.mNrRsrqTh + " " + this.mT1 + " " + this.mT2 + " " + this.mCountInT1 + " " + this.mRedirRsrpTh + " " + this.mRedirRsrqTh + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mPcellRsrpTh);
        parcel.writeInt(this.mPcellRsrqTh);
        parcel.writeInt(this.mNrRsrpTh);
        parcel.writeInt(this.mNrRsrqTh);
        parcel.writeInt(this.mT1);
        parcel.writeInt(this.mT2);
        parcel.writeInt(this.mCountInT1);
        parcel.writeInt(this.mRedirRsrpTh);
        parcel.writeInt(this.mRedirRsrqTh);
    }
}
