package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioCallPdcpCfg implements Parcelable {
    public static final Parcelable.Creator<RadioCallPdcpCfg> CREATOR = new Parcelable.Creator<RadioCallPdcpCfg>() { // from class: com.oplus.telephony.RadioCallPdcpCfg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioCallPdcpCfg createFromParcel(Parcel in) {
            return new RadioCallPdcpCfg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioCallPdcpCfg[] newArray(int size) {
            return new RadioCallPdcpCfg[size];
        }
    };
    public int mDiscardCnt;
    public int mDiscardRate;

    public RadioCallPdcpCfg(int discardRate, int discardCnt) {
        this.mDiscardRate = discardRate;
        this.mDiscardCnt = discardCnt;
    }

    protected RadioCallPdcpCfg(Parcel in) {
        this.mDiscardRate = in.readInt();
        this.mDiscardCnt = in.readInt();
    }

    public String toString() {
        return "[" + this.mDiscardRate + " " + this.mDiscardCnt + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDiscardRate);
        parcel.writeInt(this.mDiscardCnt);
    }
}
