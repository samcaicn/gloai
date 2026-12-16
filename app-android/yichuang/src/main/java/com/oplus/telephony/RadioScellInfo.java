package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioScellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioScellInfo> CREATOR = new Parcelable.Creator<RadioScellInfo>() { // from class: com.oplus.telephony.RadioScellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioScellInfo createFromParcel(Parcel in) {
            return new RadioScellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioScellInfo[] newArray(int size) {
            return new RadioScellInfo[size];
        }
    };
    private int mRsSinr;
    private int mRsrp;
    private int mRsrq;
    private int mSccDlChannel;
    private int mSccPhyCellId;
    private int mSccUlChannel;

    public RadioScellInfo(int mSccPhyCellId, int mSccUlChannel, int mSccDlChannel, int mRsrp, int mRsrq, int mRsSinr) {
        this.mSccPhyCellId = mSccPhyCellId;
        this.mSccUlChannel = mSccUlChannel;
        this.mSccDlChannel = mSccDlChannel;
        this.mRsrp = mRsrp;
        this.mRsrq = mRsrq;
        this.mRsSinr = mRsSinr;
    }

    protected RadioScellInfo(Parcel in) {
        this.mSccPhyCellId = in.readInt();
        this.mSccUlChannel = in.readInt();
        this.mSccDlChannel = in.readInt();
        this.mRsrp = in.readInt();
        this.mRsrq = in.readInt();
        this.mRsSinr = in.readInt();
    }

    public int getSccPhyCellId() {
        return this.mSccPhyCellId;
    }

    public int getSccUlChannel() {
        return this.mSccUlChannel;
    }

    public int getSccDlChannel() {
        return this.mSccDlChannel;
    }

    public int getRsrp() {
        return this.mRsrp;
    }

    public int getRsrq() {
        return this.mRsrq;
    }

    public int getRsSinr() {
        return this.mRsSinr;
    }

    public String toString() {
        return "mSccPhyCellId=" + this.mSccPhyCellId + ", mSccUlChannel=" + this.mSccUlChannel + ", mSccDlChannel=" + this.mSccDlChannel + ", mRsrp=" + this.mRsrp + ", mRsrq=" + this.mRsrq + ", mRsSinr=" + this.mRsSinr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSccPhyCellId);
        parcel.writeInt(this.mSccUlChannel);
        parcel.writeInt(this.mSccDlChannel);
        parcel.writeInt(this.mRsrp);
        parcel.writeInt(this.mRsrq);
        parcel.writeInt(this.mRsSinr);
    }
}
