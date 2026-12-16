package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NrSignalStrength implements Parcelable {
    public static final Parcelable.Creator<NrSignalStrength> CREATOR = new Parcelable.Creator<NrSignalStrength>() { // from class: com.oplus.telephony.NrSignalStrength.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NrSignalStrength createFromParcel(Parcel in) {
            return new NrSignalStrength(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NrSignalStrength[] newArray(int size) {
            return new NrSignalStrength[size];
        }
    };
    public int mRsrp;
    public int mSnr;

    public void update(int rsrp, int snr) {
        this.mRsrp = rsrp;
        this.mSnr = snr;
    }

    public NrSignalStrength() {
        this.mRsrp = Integer.MAX_VALUE;
        this.mSnr = Integer.MAX_VALUE;
    }

    protected NrSignalStrength(Parcel in) {
        this.mRsrp = in.readInt();
        this.mSnr = in.readInt();
    }

    public String toString() {
        return " mRsrp " + this.mRsrp + " mSnr " + this.mSnr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mRsrp);
        parcel.writeInt(this.mSnr);
    }
}
