package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioSignalInfo implements Parcelable {
    public static final Parcelable.Creator<RadioSignalInfo> CREATOR = new Parcelable.Creator<RadioSignalInfo>() { // from class: com.oplus.telephony.RadioSignalInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioSignalInfo createFromParcel(Parcel in) {
            return new RadioSignalInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioSignalInfo[] newArray(int size) {
            return new RadioSignalInfo[size];
        }
    };
    public int rsrp;
    public int rsrq;
    public int rssi;
    public int sinr;
    public int snr;

    public RadioSignalInfo(int rsrp, int rsrq, int sinr, int snr, int rssi) {
        this.rsrp = rsrp;
        this.rsrq = rsrq;
        this.sinr = sinr;
        this.snr = snr;
        this.rssi = rssi;
    }

    protected RadioSignalInfo(Parcel in) {
        this.rsrp = in.readInt();
        this.rsrq = in.readInt();
        this.sinr = in.readInt();
        this.snr = in.readInt();
        this.rssi = in.readInt();
    }

    public String toString() {
        return "rsrp=" + this.rsrp + ", rsrq=" + this.rsrq + ", sinr=" + this.sinr + ", snr=" + this.snr + ", rssi=" + this.rssi;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rsrp);
        parcel.writeInt(this.rsrq);
        parcel.writeInt(this.sinr);
        parcel.writeInt(this.snr);
        parcel.writeInt(this.rssi);
    }
}
